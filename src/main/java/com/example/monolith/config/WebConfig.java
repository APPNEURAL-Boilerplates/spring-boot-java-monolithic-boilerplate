package com.example.monolith.config;

import java.util.List;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final AppProperties appProperties;

    public WebConfig(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        AppProperties.Cors cors = appProperties.cors();
        if (cors == null || cors.allowedOrigins() == null || cors.allowedOrigins().isEmpty()) {
            return;
        }

        registry.addMapping("/**")
                .allowedOrigins(cors.allowedOrigins().toArray(String[]::new))
                .allowedMethods(toArrayOrDefault(cors.allowedMethods(), List.of("GET", "POST", "PATCH", "PUT", "DELETE", "OPTIONS")))
                .allowedHeaders(toArrayOrDefault(cors.allowedHeaders(), List.of("*")))
                .allowCredentials(cors.allowCredentials());
    }

    private static String[] toArrayOrDefault(List<String> values, List<String> defaultValues) {
        List<String> result = values == null || values.isEmpty() ? defaultValues : values;
        return result.toArray(String[]::new);
    }
}
