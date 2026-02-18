package com.example.htmltoexcel.autoconfig;

import com.example.htmltoexcel.core.HtmlToExcelService;
import com.example.htmltoexcel.core.HtmlToExcelServiceImpl;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@AutoConfiguration
@EnableConfigurationProperties(HtmlToExcelProperties.class)
public class HtmlToExcelAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.build();
    }

    @Bean
    @ConditionalOnMissingBean
    public HtmlToExcelService htmlToExcelService(
            HtmlToExcelProperties props,
            RestTemplate restTemplate) {

        return new HtmlToExcelServiceImpl(props, restTemplate);
    }
}
