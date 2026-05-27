package org.example.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * 文件上传响应 DTO
 */
@Setter
@Getter
public class FileUploadRes {

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 文件存储路径
     */
    private String filePath;

    /**
     * 文件大小，单位为字节
     */
    private Long fileSize;

    public FileUploadRes() {
    }

    /**
     * 创建文件上传响应。
     *
     * @param fileName 文件名称
     * @param filePath 文件存储路径
     * @param fileSize 文件大小，单位为字节
     */
    public FileUploadRes(String fileName, String filePath, Long fileSize) {
        this.fileName = fileName;
        this.filePath = filePath;
        this.fileSize = fileSize;
    }

}
