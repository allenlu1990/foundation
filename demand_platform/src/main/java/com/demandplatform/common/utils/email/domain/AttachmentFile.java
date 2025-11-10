package com.demandplatform.common.utils.email.domain;

public class AttachmentFile {

    private String fileName; // 附件展示名字
    private String filePath; // 附件完整地址

    public AttachmentFile(String fileName, String filePath) {
        this.fileName = fileName;
        this.filePath = filePath;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}
