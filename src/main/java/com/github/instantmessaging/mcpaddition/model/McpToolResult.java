package com.github.instantmessaging.mcpaddition.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Result wrapper for MCP tool execution
 */
public class McpToolResult {

    @JsonProperty("content")
    private String content;

    @JsonProperty("isError")
    private boolean isError;

    @JsonProperty("errorMessage")
    private String errorMessage;

    public McpToolResult() {}

    public McpToolResult(String content) {
        this.content = content;
        this.isError = false;
    }

    public McpToolResult(String errorMessage, boolean isError) {
        this.errorMessage = errorMessage;
        this.isError = isError;
    }

    public static McpToolResult success(String content) {
        return new McpToolResult(content);
    }

    public static McpToolResult success(int result) {
        return new McpToolResult(String.valueOf(result));
    }

    public static McpToolResult error(String errorMessage) {
        return new McpToolResult(errorMessage, true);
    }

    // Getters and setters
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isError() {
        return isError;
    }

    public void setError(boolean error) {
        isError = error;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}