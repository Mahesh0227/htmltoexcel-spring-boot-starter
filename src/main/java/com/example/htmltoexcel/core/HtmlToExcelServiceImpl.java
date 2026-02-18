package com.example.htmltoexcel.core;

import com.example.htmltoexcel.autoconfig.HtmlToExcelProperties;
import com.example.htmltoexcel.dto.ConvertResponseDto;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Objects;

public class HtmlToExcelServiceImpl implements HtmlToExcelService {

    private final String baseUrl;
    private final String apiKey;
    private final RestTemplate restTemplate;

    public HtmlToExcelServiceImpl(HtmlToExcelProperties props,
                                  RestTemplate restTemplate) {
        this.baseUrl = props.getBaseUrl();
        this.apiKey = props.getApiKey();
        this.restTemplate = restTemplate;
    }

    @Override
    public byte[] convert(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File must not be empty");
        }

        String convertUrl = baseUrl + "/v1/convert/main/html/to/excel";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.set("x-api-key", apiKey);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();

        body.add("file", new ByteArrayResource(file.getBytes()) {
            @Override
            public String getFilename() {
                return Objects.requireNonNull(file.getOriginalFilename());
            }
        });

        HttpEntity<MultiValueMap<String, Object>> request =
                new HttpEntity<>(body, headers);

        ResponseEntity<ConvertResponseDto> convertResponse;

        try {
            convertResponse = restTemplate.exchange(
                    convertUrl,
                    HttpMethod.POST,
                    request,
                    ConvertResponseDto.class
            );
        } catch (HttpClientErrorException e) {
            throw new RuntimeException(
                    "Convert API Error: " +
                            e.getStatusCode() + " → " +
                            e.getResponseBodyAsString(), e);
        }

        ConvertResponseDto responseBody = convertResponse.getBody();

        if (responseBody == null ||
                responseBody.getFiles() == null ||
                responseBody.getFiles().isEmpty()) {

            throw new RuntimeException("No files returned from convert API");
        }

        String downloadUrl = responseBody.getFiles().get(0).getUrl();

        // DOWNLOAD EXCEL

        HttpHeaders downloadHeaders = new HttpHeaders();
        downloadHeaders.set("x-api-key", apiKey);

        HttpEntity<Void> downloadRequest =
                new HttpEntity<>(downloadHeaders);

        ResponseEntity<byte[]> excelResponse;

        try {
            excelResponse = restTemplate.exchange(
                    downloadUrl,
                    HttpMethod.GET,
                    downloadRequest,
                    byte[].class
            );
        } catch (HttpClientErrorException e) {
            throw new RuntimeException(
                    "Download API Error: " +
                            e.getStatusCode() + " → " +
                            e.getResponseBodyAsString(), e);
        }

        return excelResponse.getBody();
    }
}
