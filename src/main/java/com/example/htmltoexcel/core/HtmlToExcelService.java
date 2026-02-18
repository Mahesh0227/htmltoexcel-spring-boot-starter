package com.example.htmltoexcel.core;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public interface HtmlToExcelService {

    byte[] convert(MultipartFile file) throws IOException;

}
