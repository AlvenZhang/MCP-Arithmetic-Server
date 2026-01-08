package com.github.instantmessaging.mcpaddition.mcp;

import com.github.instantmessaging.mcpaddition.tools.McpTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Registry for all available MCP tools
 */
@Component
public class McpToolRegistry {

    private final Map<String, McpTool> tools = new HashMap<>();

    @Autowired
    private List<McpTool> mcpTools;

    @PostConstruct
    public void registerTools() {
        for (McpTool tool : mcpTools) {
            tools.put(tool.getName(), tool);
        }
    }

    /**
     * Get a tool by name
     * @param name tool name
     * @return the tool or null if not found
     */
    public McpTool getTool(String name) {
        return tools.get(name);
    }

    /**
     * Get all available tools
     * @return map of tool name to tool instance
     */
    public Map<String, McpTool> getAllTools() {
        return new HashMap<>(tools);
    }

    /**
     * Check if a tool exists
     * @param name tool name
     * @return true if tool exists
     */
    public boolean hasTool(String name) {
        return tools.containsKey(name);
    }

    /**
     * Get the list of all tool names
     * @return list of tool names
     */
    public List<String> getToolNames() {
        return List.copyOf(tools.keySet());
    }
}