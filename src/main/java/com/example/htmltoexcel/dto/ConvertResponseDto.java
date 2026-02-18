package com.example.htmltoexcel.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class ConvertResponseDto {

    @JsonProperty("ConversionCost")
    private int conversionCost;

    @JsonProperty("Files")
    private List<FileInfoDto> files;

    public int getConversionCost() {
        return conversionCost;
    }

    public void setConversionCost(int conversionCost) {
        this.conversionCost = conversionCost;
    }

    public List<FileInfoDto> getFiles() {
        return files;
    }

    public void setFiles(List<FileInfoDto> files) {
        this.files = files;
    }
}
