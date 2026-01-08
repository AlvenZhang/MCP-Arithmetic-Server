package com.github.instantmessaging.mcpaddition.tools;

import com.github.instantmessaging.mcpaddition.model.McpToolResult;

import java.util.Map;

/**
 * Base interface for all MCP tools
 */
public interface McpTool {

    /**
     * Get the name of this tool
     * @return tool name
     */
    String getName();

    /**
     * Get the description of this tool
     * @return tool description
     */
    String getDescription();

    /**
     * Get the input schema for this tool
     * @return JSON schema for input parameters
     */
    Map<String, Object> getInputSchema();

    /**
     * Execute the tool with given arguments
     * @param arguments input arguments
     * @return tool execution result
     */
    McpToolResult execute(Map<String, Object> arguments);
}