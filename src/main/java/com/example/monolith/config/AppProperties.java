package com.example.monolith.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private String name;
    private String version;
    private String environment;
    private CorsProperties cors = new CorsProperties();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public CorsProperties getCors() {
        return cors;
    }

    public void setCors(CorsProperties cors) {
        this.cors = cors;
    }

    public Cors cors() {
        return new Cors(cors);
    }

    public record Cors(
            java.util.List<String> allowedOrigins,
            java.util.List<String> allowedMethods,
            java.util.List<String> allowedHeaders,
            boolean allowCredentials
    ) {
        public Cors(CorsProperties corsProperties) {
            this(
                    corsProperties.getAllowedOrigins(),
                    corsProperties.getAllowedMethods(),
                    corsProperties.getAllowedHeaders(),
                    false
            );
        }
    }
}
