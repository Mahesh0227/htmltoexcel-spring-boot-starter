package com.example.htmltoexcel.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FileInfoDto {

    @JsonProperty("FileName")
    private String fileName;

    @JsonProperty("FileExt")
    private String fileExt;

    @JsonProperty("FileSize")
    private long fileSize;

    @JsonProperty("FileId")
    private String fileId;

    @JsonProperty("Url")
    private String url;

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileExt() {
        return fileExt;
    }

    public void setFileExt(String fileExt) {
        this.fileExt = fileExt;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
