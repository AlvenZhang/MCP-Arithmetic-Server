package com.github.instantmessaging.mcpaddition.tools;

import com.github.instantmessaging.mcpaddition.exception.McpException;
import com.github.instantmessaging.mcpaddition.model.McpToolResult;

import java.util.HashMap;
import java.util.Map;

/**
 * Abstract base class for arithmetic operation tools
 */
public abstract class ArithmeticTool implements McpTool {

    /**
     * Validate that the required integer parameters are present and valid
     * @param arguments input arguments
     * @param paramNames parameter names to validate
     * @throws McpException if validation fails
     */
    protected void validateIntegerInputs(Map<String, Object> arguments, String... paramNames) {
        for (String paramName : paramNames) {
            if (!arguments.containsKey(paramName)) {
                throw new McpException("Missing required parameter: " + paramName);
            }

            Object value = arguments.get(paramName);
            if (!(value instanceof Number)) {
                throw new McpException("Parameter " + paramName + " must be a number");
            }
        }
    }

    /**
     * Extract integer value from arguments
     * @param arguments input arguments
     * @param paramName parameter name
     * @return integer value
     */
    protected int getIntegerValue(Map<String, Object> arguments, String paramName) {
        Object value = arguments.get(paramName);
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        throw new McpException("Parameter " + paramName + " is not a valid integer");
    }

    /**
     * Create a standard input schema for two integer parameters
     * @param param1Name first parameter name
     * @param param1Description first parameter description
     * @param param2Name second parameter name
     * @param param2Description second parameter description
     * @return input schema
     */
    protected Map<String, Object> createTwoIntegerSchema(String param1Name, String param1Description,
                                                        String param2Name, String param2Description) {
        Map<String, Object> schema = new HashMap<>();
        schema.put("type", "object");

        Map<String, Object> properties = new HashMap<>();

        Map<String, Object> param1 = new HashMap<>();
        param1.put("type", "integer");
        param1.put("description", param1Description);
        properties.put(param1Name, param1);

        Map<String, Object> param2 = new HashMap<>();
        param2.put("type", "integer");
        param2.put("description", param2Description);
        properties.put(param2Name, param2);

        schema.put("properties", properties);
        schema.put("required", new String[]{param1Name, param2Name});

        return schema;
    }
}