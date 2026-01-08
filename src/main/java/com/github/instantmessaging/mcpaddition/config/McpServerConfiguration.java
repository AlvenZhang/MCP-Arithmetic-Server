package com.github.instantmessaging.mcpaddition.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for MCP server components
 */
@Configuration
public class McpServerConfiguration {

    /**
     * Configure ObjectMapper for JSON processing
     */
    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        // Configure mapper for proper JSON handling
        mapper.findAndRegisterModules();
        return mapper;
    }
}