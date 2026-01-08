package com.github.instantmessaging.mcpaddition.tools;

import com.github.instantmessaging.mcpaddition.exception.McpException;
import com.github.instantmessaging.mcpaddition.model.McpToolResult;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Tool for multiplying two integers
 */
@Component
public class MultiplicationTool extends ArithmeticTool {

    @Override
    public String getName() {
        return "multiply";
    }

    @Override
    public String getDescription() {
        return "Multiplies two integers";
    }

    @Override
    public Map<String, Object> getInputSchema() {
        return createTwoIntegerSchema(
            "a", "First integer to multiply",
            "b", "Second integer to multiply"
        );
    }

    @Override
    public McpToolResult execute(Map<String, Object> arguments) {
        try {
            // Validate inputs
            validateIntegerInputs(arguments, "a", "b");

            // Extract values
            int a = getIntegerValue(arguments, "a");
            int b = getIntegerValue(arguments, "b");

            // Perform calculation
            int result = a * b;

            // Return success result
            return McpToolResult.success(result);

        } catch (McpException e) {
            // Return error result with simple message
            return McpToolResult.error(e.getMessage());
        } catch (Exception e) {
            // Handle unexpected errors
            return McpToolResult.error("An error occurred during multiplication");
        }
    }
}