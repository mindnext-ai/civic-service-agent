package com.zzys.service.impl;


import com.zzys.controller.SysUserController;
import com.zzys.entity.UploadFile;
import com.zzys.entity.User;
import com.zzys.repository.UploadFileMapper;
import com.zzys.repository.UserMapper;
import com.zzys.service.UploadFileService;
import com.zzys.utils.GetCurrentUserUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 文件上传实现类
 */
@Service
public class UploadFileServiceImpl implements UploadFileService {
    private static final Logger log = LoggerFactory.getLogger(SysUserController.class);
    @Autowired
    private UploadFileMapper uploadFileMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private GetCurrentUserUtils getCurrentUserUtils;
    @Override
    public UploadFile uploadFile(MultipartFile file, String authority) {
        //1.验证文件是否为空
        if (file.isEmpty()) {
            throw new RuntimeException("文件不能为空");
        }
        //2.验证文件查看权级
        if (authority.isEmpty()) {
            throw new RuntimeException("文件查看权级不能为空");
        }
        // 创建目录
        String basePath = System.getenv("APPDATA") + "/intelligent-agricultule/uploadFile";
        File baseDir = new File(basePath);
        if (!baseDir.exists()) {
            baseDir.mkdirs(); // 创建目录
        }

        // 拼接完整路径
        String authorityPath = basePath + "/" + authority;
        File authorityDir = new File(authorityPath);
        if (!authorityDir.exists()) {
            authorityDir.mkdirs(); // 创建权限目录
        }
        String path = authorityPath + "/" + file.getOriginalFilename();
        log.info("文件保存路径: {}", path);


        //4.保存文件
        // 验证文件是否已存在
        File targetFile = new File(path);
        Boolean exists = targetFile.exists();
        try {
            file.transferTo(new File(path));
            log.info("文件保存成功");
        }
        catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("文件保存失败");
        }
        //5.存储文件对象
        UploadFile uploadFile = null;
        if(!exists){
            uploadFile = new UploadFile();
            uploadFile.setName(file.getOriginalFilename());
            uploadFile.setAddress(path);
            uploadFile.setAuthority(authority);
            uploadFile.setCreateTime(java.time.LocalDateTime.now());
            // 获取当前登录用户
            String username = getCurrentUserUtils.getCurrentUser().getUsername();
            uploadFile.setUserName(username);
            uploadFileMapper.insert(uploadFile);
            log.info("文件对象保存成功");
        } else {
            // 如果文件已存在，尝试查找数据库中的记录
            uploadFile = getFileByPathAndName(path);
        }
        return uploadFile;
    }
    
    @Override
    public UploadFile getFileByPathAndName(String path) {
        // 根据文件路径查询
        List<UploadFile> files = uploadFileMapper.selectByPath(path);
        if (files != null && !files.isEmpty()) {
            return files.get(0);
        }
        return null;
    }

    @Override
    public List<UploadFile> getFileList(String authority, String search, Integer page, Integer size) throws Exception {
        //1. 获取当前用户权限
        User user = getCurrentUserUtils.getCurrentUser();
        String authorities = user.getAuthoritys();

        // 简化逻辑：如果authority为'all'，查询用户有权限的所有文件
        // 如果authority为具体部门，只查询该部门（需要权限验证）
        boolean queryAll = "all".equals(authority);

        List<UploadFile> allFiles;
        
        if (queryAll) {
            // 查询所有部门的文件（排除authority='all'的文件，因为all不是部门）
            allFiles = uploadFileMapper.getFileList(null, search, 0, 10000);
            
            // 如果用户没有'all'权限，需要过滤出用户有权限的部门
            if (!authorities.contains("all")) {
                String[] userAuths = authorities.split(",");
                java.util.List<String> userAuthList = new java.util.ArrayList<>();
                for (String auth : userAuths) {
                    userAuthList.add(auth.trim());
                }
                final java.util.List<String> finalUserAuthList = userAuthList;
                allFiles = allFiles.stream()
                    .filter(file -> finalUserAuthList.contains(file.getAuthority()))
                    .collect(java.util.stream.Collectors.toList());
            }
        } else {
            // 查询具体部门，检查用户权限
            if (!authorities.contains("all") && !authorities.contains(authority)) {
                log.warn("用户无当前部门文件查看权限");
                throw new Exception("用户无当前部门文件查看权限");
            }
            // 直接使用Mapper的分页查询
            int offset = (page - 1) * size;
            return uploadFileMapper.getFileList(authority, search, offset, size);
        }
        
        // 手动分页（查询所有时）
        int offset = (page - 1) * size;
        int total = allFiles.size();
        int start = offset;
        int end = Math.min(offset + size, total);
        if (start >= total) {
            return new java.util.ArrayList<>();
        }
        return allFiles.subList(start, end);
    }

    @Override
    public void deleteFile(Long id, String authority) {
        //1. 获取当前用户权限
        // 获取当前登录用户
        User user = getCurrentUserUtils.getCurrentUser();
        String authorities = user.getAuthoritys();
        User.UserRole role = user.getRole();

        //2. 验证权限
        if(role != User.UserRole.SUPER_ADMIN && role != User.UserRole.ADMIN){
            log.warn("用户无删除权限");
            throw new RuntimeException("用户无删除权限");
        }
        if(!authorities.contains("all") && !authorities.contains(authority)){
            log.warn("用户无当前部门文件删除权限");
            throw new RuntimeException("用户无当前部门文件删除权限");
        }

        //3. 删除本地文件
        UploadFile uploadFile = uploadFileMapper.selectById(id);
        String path = uploadFile.getAddress();
        File file = new File(path);
        if(file.exists()){
            file.delete();
            log.info("文件删除成功");
        }
        else{
            log.warn("文件不存在");
            throw new RuntimeException("文件不存在");
        }

        //4. 删除数据库文件记录
        try {
            uploadFileMapper.deleteById(id);
            log.info("文件删除成功");
        }
        catch (Exception e) {
            e.printStackTrace();
            log.warn("文件删除失败");
            throw new RuntimeException("文件删除失败");
        }
    }

    @Override
    public UploadFile getFileById(Long id) {
        //1. 获取文件对象
        UploadFile uploadFile = uploadFileMapper.selectById(id);
        return uploadFile;
    }


}
