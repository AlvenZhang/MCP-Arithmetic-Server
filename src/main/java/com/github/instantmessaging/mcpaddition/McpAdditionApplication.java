package com.github.instantmessaging.mcpaddition;

import com.github.instantmessaging.mcpaddition.config.McpProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(McpProperties.class)
public class McpAdditionApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpAdditionApplication.class, args);
    }

}
