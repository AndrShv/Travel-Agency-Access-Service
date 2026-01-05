package com.example.project.config;


import com.example.project.feign.FeignClientInterceptor;
import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;

@Configuration
public class FeignConfig {

    @Bean
    public RequestInterceptor requestInterceptor(OAuth2AuthorizedClientService authorizedClientService) {
        return new FeignClientInterceptor(authorizedClientService);
    }
}
