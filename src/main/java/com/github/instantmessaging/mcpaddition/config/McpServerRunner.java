package com.github.instantmessaging.mcpaddition.config;

import com.github.instantmessaging.mcpaddition.mcp.McpServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * CommandLineRunner to start the MCP server
 */
@Component
public class McpServerRunner implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(McpServerRunner.class);

    @Autowired
    private McpServer mcpServer;

    @Autowired
    private McpProperties mcpProperties;

    @Override
    public void run(String... args) throws Exception {
        if (mcpProperties.getServer().isEnabled()) {
            logger.info("Starting MCP server: {} v{}",
                       mcpProperties.getServer().getName(),
                       mcpProperties.getServer().getVersion());

            // Start the MCP server (this will block and listen for requests)
            mcpServer.start();
        } else {
            logger.info("MCP server is disabled");
        }
    }
}