package com.github.instantmessaging.mcpaddition.exception;

/**
 * Base exception for MCP-related errors
 */
public class McpException extends RuntimeException {

    public McpException(String message) {
        super(message);
    }

    public McpException(String message, Throwable cause) {
        super(message, cause);
    }
}