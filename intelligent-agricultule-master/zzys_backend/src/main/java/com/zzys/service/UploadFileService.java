package com.zzys.service;

import com.zzys.entity.UploadFile;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UploadFileService {

    // 上传文件
    UploadFile uploadFile(MultipartFile file, String authority);

    //获取文件列表
    List<UploadFile> getFileList(String authority, String search, Integer page, Integer size) throws  Exception;

    // 删除文件
    void deleteFile(Long id, String authority);

    UploadFile getFileById(Long id);
    
    // 根据文件路径和文件名查找文件
    UploadFile getFileByPathAndName(String path);
}
