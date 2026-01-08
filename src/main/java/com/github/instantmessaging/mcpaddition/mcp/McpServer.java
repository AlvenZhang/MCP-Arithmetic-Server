package com.github.instantmessaging.mcpaddition.mcp;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.instantmessaging.mcpaddition.model.McpRequest;
import com.github.instantmessaging.mcpaddition.model.McpResponse;
import com.github.instantmessaging.mcpaddition.model.McpToolResult;
import com.github.instantmessaging.mcpaddition.tools.McpTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Core MCP server implementation
 */
@Component
public class McpServer {

    @Autowired
    private McpToolRegistry toolRegistry;

    @Autowired
    private ObjectMapper objectMapper;

    private BufferedReader reader;
    private PrintWriter writer;

    /**
     * Start the MCP server and listen for requests
     */
    public void start() {
        reader = new BufferedReader(new InputStreamReader(System.in));
        writer = new PrintWriter(System.out, true);

        try {
            String line;
            while ((line = reader.readLine()) != null) {
                processRequest(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading from stdin: " + e.getMessage());
        }
    }

    /**
     * Process incoming MCP request
     * @param requestLine JSON request line
     */
    private void processRequest(String requestLine) {
        try {
            McpRequest request = objectMapper.readValue(requestLine, McpRequest.class);

            // Log incoming request
            System.err.println("MCP REQUEST: " + request.getMethod() + " (ID: " + request.getId() + ")");

            // Check if this is a notification (no id) - notifications should not receive a response
            boolean isNotification = request.getId() == null || request.getId().isEmpty();

            if (!isNotification) {
                // Only send response for requests with an id
                McpResponse response = handleRequest(request);
                String responseJson = objectMapper.writeValueAsString(response);
                writer.println(responseJson);

                // Log response
                System.err.println("MCP RESPONSE: " + request.getMethod() + " completed");
            } else {
                // Handle notification silently (no response)
                handleRequest(request);
                System.err.println("MCP NOTIFICATION: " + request.getMethod() + " handled (no response)");
            }

        } catch (Exception e) {
            System.err.println("MCP ERROR: " + e.getMessage());
            // Only send error response if we can determine it's not a notification
            // For parse errors, we can't determine this, so skip error response
            // The client will handle the missing response appropriately
        }
    }

    /**
     * Handle MCP request and generate response
     * @param request MCP request
     * @return MCP response
     */
    private McpResponse handleRequest(McpRequest request) {
        String method = request.getMethod();
        String id = request.getId();

        switch (method) {
            case "initialize":
                return handleInitialize(id);

            case "tools/list":
                return handleToolsList(id);

            case "tools/call":
                return handleToolCall(id, request.getParams());

            default:
                return McpResponse.error(id, -32601, "Method not found");
        }
    }

    /**
     * Handle initialize request
     */
    private McpResponse handleInitialize(String id) {
        Map<String, Object> result = new HashMap<>();
        result.put("protocolVersion", "2024-11-05");

        Map<String, Object> capabilities = new HashMap<>();
        capabilities.put("tools", Map.of());
        result.put("capabilities", capabilities);

        Map<String, Object> serverInfo = new HashMap<>();
        serverInfo.put("name", "arithmetic-server");
        serverInfo.put("version", "1.0.0");
        result.put("serverInfo", serverInfo);

        return McpResponse.success(id, result);
    }

    /**
     * Handle tools/list request
     */
    private McpResponse handleToolsList(String id) {
        List<Map<String, Object>> tools = new ArrayList<>();

        for (McpTool tool : toolRegistry.getAllTools().values()) {
            Map<String, Object> toolInfo = new HashMap<>();
            toolInfo.put("name", tool.getName());
            toolInfo.put("description", tool.getDescription());
            toolInfo.put("inputSchema", tool.getInputSchema());
            tools.add(toolInfo);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("tools", tools);

        return McpResponse.success(id, result);
    }

    /**
     * Handle tools/call request
     */
    private McpResponse handleToolCall(String id, Map<String, Object> params) {
        if (params == null) {
            return McpResponse.error(id, -32602, "Invalid params");
        }

        String toolName = (String) params.get("name");
        if (toolName == null) {
            return McpResponse.error(id, -32602, "Missing tool name");
        }

        McpTool tool = toolRegistry.getTool(toolName);
        if (tool == null) {
            return McpResponse.error(id, -32602, "Tool not found: " + toolName);
        }

        @SuppressWarnings("unchecked")
        Map<String, Object> arguments = (Map<String, Object>) params.get("arguments");
        if (arguments == null) {
            arguments = new HashMap<>();
        }

        try {
            // Log tool execution
            System.err.println("EXECUTING TOOL: " + toolName + " with arguments: " + arguments);

            McpToolResult toolResult = tool.execute(arguments);

            Map<String, Object> result = new HashMap<>();
            List<Map<String, Object>> content = new ArrayList<>();

            Map<String, Object> textContent = new HashMap<>();
            textContent.put("type", "text");

            if (toolResult.isError()) {
                textContent.put("text", "Error: " + toolResult.getErrorMessage());
                System.err.println("TOOL ERROR: " + toolResult.getErrorMessage());
            } else {
                textContent.put("text", toolResult.getContent());
                System.err.println("TOOL RESULT: " + toolResult.getContent());
            }

            content.add(textContent);
            result.put("content", content);

            return McpResponse.success(id, result);

        } catch (Exception e) {
            System.err.println("TOOL EXCEPTION: " + e.getMessage());
            return McpResponse.error(id, -32603, "Internal error: " + e.getMessage());
        }
    }
}