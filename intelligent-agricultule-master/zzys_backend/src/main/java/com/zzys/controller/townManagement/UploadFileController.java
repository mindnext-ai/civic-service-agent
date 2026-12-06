package com.zzys.controller.townManagement;

import com.zzys.common.dto.ApiResponse;
import com.zzys.entity.UploadFile;
import com.zzys.service.UploadFileService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * 上传文件控制器
 */
@RestController
@RequestMapping("/uploadFile")
@Tag(name = "上传文件管理", description = "上传文件相关接口")
public class UploadFileController {

    private static final Logger log = LoggerFactory.getLogger(UploadFileController.class);
    @Autowired
    private UploadFileService uploadFileService;


    /**
     * 上传文件
     */
    @PostMapping("/upload")
    public ApiResponse uploadFile(@RequestParam MultipartFile file,
                                  @RequestParam String authority) throws Exception{
        log.info("上传文件: {},权限:{}", file.getOriginalFilename(), authority);
        try{
            UploadFile uploadedFile = uploadFileService.uploadFile(file, authority);
            if (uploadedFile != null) {
                return ApiResponse.success(uploadedFile, "上传成功");
            } else {
                return ApiResponse.success("上传成功，但文件信息未保存到数据库");
            }
        }
        catch (Exception e){
            return ApiResponse.error("上传失败,失败原因:{}"+ e.getMessage());
        }
    }

    /**
     * 获取文件列表
     */
    @GetMapping
    public ApiResponse getFileList(@RequestParam("authority") String authority,
                                   @RequestParam(defaultValue = "") String search,
                                   @RequestParam(defaultValue = "1") Integer page,
                                   @RequestParam(defaultValue = "10") Integer size){
        log.info("获取文件列表,权限:{},查询条件:{}", authority, search);
        try {
            return ApiResponse.success(uploadFileService.getFileList(authority,search, page, size));
        }
        catch (Exception e){
            return ApiResponse.error("获取文件列表失败,失败原因:"+e.getMessage());
        }
    }

    //删除文件
    @DeleteMapping("/{id}")
    public ApiResponse deleteFile(@PathVariable Long id,@RequestParam String authority)  {
        log.info("删除文件:{},删除文件所需权限:{}", id, authority);
        try {
            uploadFileService.deleteFile(id, authority);
            return ApiResponse.success("删除成功");
        }
        catch (Exception e){
            return ApiResponse.error("删除失败,失败原因:{}"+ e.getMessage());
        }
    }

    //根据id获取文件
    @GetMapping("/{id}")
    public ApiResponse getFileById(@PathVariable Long id){
        log.info("根据id获取文件:{}", id);
        try {
            return ApiResponse.success(uploadFileService.getFileById(id));
        }
        catch (Exception e){
            return ApiResponse.error("获取文件失败,失败原因:{}"+e.getMessage());
        }
    }

    /**
     * 文件直接预览接口 - 返回文件流
     * GET /uploadFile/{id}/preview
     */
    @GetMapping("/{id}/preview")
    public ResponseEntity<Resource> previewFile(@PathVariable Long id,
                                                @RequestParam(required = false) String authority) {
        try {
            log.info("预览文件:{}", id);

            // 1. 获取文件信息
            UploadFile file = uploadFileService.getFileById(id);
            if (file == null) {
                log.warn("文件预览失败：文件ID {} 不存在", id);
                return ResponseEntity.notFound().build();
            }

            // 2. 权限验证（如果需要）
            if (authority != null) {
                // 这里可以添加权限验证逻辑
                // if (!uploadFileService.hasPermission(file, authority)) {
                //     return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
                // }
            }

            // 3. 检查文件是否存在且可读
            Path filePath = Paths.get(file.getAddress());
            if (!Files.exists(filePath) || !Files.isReadable(filePath)) {
                log.error("文件预览失败：文件路径 {} 不可访问或不存在", file.getAddress());
                return ResponseEntity.notFound().build();
            }

            // 4. 创建文件资源
            Resource resource = new FileSystemResource(filePath.toFile());

            // 5. 根据文件类型设置Content-Type
            String contentType = getContentType(file.getName());

            // 6. 返回文件流（inline显示，不下载）
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + file.getName() + "\"")
                    .body(resource);

        } catch (Exception e) {
            log.error("文件预览失败，ID: {}，原因: {}", id, e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }


    /**
     * 文件下载接口
     * GET /uploadFile/{id}/download
     */
    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> downloadFile(@PathVariable Long id) {
        try {
            log.info("下载文件:{}", id);

            // 1. 获取文件信息
            UploadFile file = uploadFileService.getFileById(id);
            if (file == null) {
                log.warn("文件下载失败：文件ID {} 不存在", id);
                return ResponseEntity.notFound().build();
            }

            // 2. 检查文件是否存在且可读
            Path filePath = Paths.get(file.getAddress());
            if (!Files.exists(filePath) || !Files.isReadable(filePath)) {
                log.error("文件下载失败：文件路径 {} 不可访问或不存在", file.getAddress());
                return ResponseEntity.notFound().build();
            }

            // 3. 创建文件资源
            Resource resource = new FileSystemResource(filePath.toFile());

            // 4. 根据文件类型设置Content-Type
            String contentType = getContentType(file.getName());

            // 5. 对文件名进行URL编码，处理中文和特殊字符
            String encodedFileName = URLEncoder.encode(file.getName(), StandardCharsets.UTF_8.toString())
                    .replace("+", "%20");

            // 6. 返回文件流
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + encodedFileName + "\"")
                    .body(resource);

        } catch (Exception e) {
            log.error("文件下载失败，ID: {}，原因: {}", id, e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 辅助方法：根据文件名获取Content-Type
     */
    private String getContentType(String fileName) {
        String fileExtension = "";
        int dotIndex = fileName.lastIndexOf(".");
        if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
            fileExtension = fileName.substring(dotIndex + 1).toLowerCase();
        }

        switch (fileExtension) {
            case "pdf":
                return "application/pdf";
            case "doc":
                return "application/msword";
            case "docx":
                return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case "xls":
                return "application/vnd.ms-excel";
            case "xlsx":
                return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            case "ppt":
                return "application/vnd.ms-powerpoint";
            case "pptx":
                return "application/vnd.openxmlformats-officedocument.presentationml.presentation";
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "gif":
                return "image/gif";
            case "txt":
                return "text/plain";
            case "zip":
                return "application/zip";
            case "rar":
                return "application/x-rar-compressed";
            case "mp3":
                return "audio/mpeg";
            case "mp4":
                return "video/mp4";
            case "avi":
                return "video/x-msvideo";
            case "mov":
                return "video/quicktime";
            default:
                return "application/octet-stream"; // 默认二进制流
        }
    }

    /**
     * 构建预览 HTML 页面
     */
    /**
     * 构建预览 HTML 页面
     */
    private String buildPreviewHtml(String fileName, String fileId) {
        // 使用HTTP接口而不是本地文件路径
        String previewUrl = "/uploadFile/" + fileId + "/preview";

        return "<!DOCTYPE html>" +
                "<html lang=\"zh-CN\">" +
                "<head>" +
                "<meta charset=\"UTF-8\">" +
                "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">" +
                "<title>文件预览 - " + fileName + "</title>" +
                "<style>" +
                "body {" +
                "  margin: 0;" +
                "  padding: 0;" +
                "  font-family: Arial, sans-serif;" +
                "  background-color: #f5f5f5;" +
                "}" +
                ".header {" +
                "  background: #fff;" +
                "  padding: 10px 20px;" +
                "  border-bottom: 1px solid #ddd;" +
                "  display: flex;" +
                "  justify-content: space-between;" +
                "  align-items: center;" +
                "}" +
                ".title {" +
                "  font-size: 16px;" +
                "  font-weight: bold;" +
                "  color: #333;" +
                "}" +
                ".loading {" +
                "  text-align: center;" +
                "  padding: 50px;" +
                "  color: #666;" +
                "}" +
                "iframe {" +
                "  width: 100%;" +
                "  height: calc(100vh - 60px);" +
                "  border: none;" +
                "  background: #fff;" +
                "}" +
                "</style>" +
                "</head>" +
                "<body>" +
                "<div class=\"header\">" +
                "<div class=\"title\">文件预览 - " + fileName + "</div>" +
                "<div>正在加载预览...</div>" +
                "</div>" +
                "<div class=\"loading\" id=\"loading\">正在加载文件预览，请稍候...</div>" +
                "<iframe src=\"" + previewUrl + "\" frameborder=\"0\" style=\"display: none;\" id=\"previewFrame\"></iframe>" +
                "<script>" +
                "const iframe = document.getElementById('previewFrame');" +
                "const loading = document.getElementById('loading');" +
                "iframe.onload = function() {" +
                "  loading.style.display = 'none';" +
                "  iframe.style.display = 'block';" +
                "};" +
                "iframe.onerror = function() {" +
                "  loading.innerHTML = '文件预览失败，请尝试下载文件查看';" +
                "};" +
                "</script>" +
                "</body>" +
                "</html>";
    }

    /**
     * 构建错误页面 HTML
     */
    private String buildErrorHtml(String title, String message) {
        return String.format("""
        <!DOCTYPE html>
        <html lang="zh-CN">
        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>%s</title>
            <style>
                body {
                    margin: 0;
                    padding: 0;
                    font-family: Arial, sans-serif;
                    background-color: #f5f5f5;
                    display: flex;
                    justify-content: center;
                    align-items: center;
                    height: 100vh;
                }
                .error-container {
                    background: #fff;
                    padding: 40px;
                    border-radius: 8px;
                    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
                    text-align: center;
                    max-width: 500px;
                }
                .error-icon {
                    font-size: 64px;
                    margin-bottom: 20px;
                    color: #dc3545;
                }
                .error-title {
                    font-size: 24px;
                    margin-bottom: 15px;
                    color: #333;
                }
                .error-message {
                    font-size: 16px;
                    color: #666;
                    margin-bottom: 30px;
                    line-height: 1.5;
                }
                .back-btn {
                    background-color: #007bff;
                    color: white;
                    padding: 12px 24px;
                    border: none;
                    border-radius: 4px;
                    text-decoration: none;
                    font-size: 16px;
                    cursor: pointer;
                    transition: background-color 0.3s;
                }
                .back-btn:hover {
                    background-color: #0056b3;
                }
            </style>
        </head>
        <body>
            <div class="error-container">
                <div class="error-icon">⚠️</div>
                <div class="error-title">%s</div>
                <div class="error-message">%s</div>
                <button class="back-btn" onclick="window.close()">关闭窗口</button>
            </div>
        </body>
        </html>
        """, title, title, message);
    }
}
