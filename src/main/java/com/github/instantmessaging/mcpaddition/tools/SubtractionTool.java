package com.github.instantmessaging.mcpaddition.tools;

import com.github.instantmessaging.mcpaddition.exception.McpException;
import com.github.instantmessaging.mcpaddition.model.McpToolResult;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Tool for subtracting two integers
 */
@Component
public class SubtractionTool extends ArithmeticTool {

    @Override
    public String getName() {
        return "subtract";
    }

    @Override
    public String getDescription() {
        return "Subtracts the second integer from the first";
    }

    @Override
    public Map<String, Object> getInputSchema() {
        return createTwoIntegerSchema(
            "a", "Integer to subtract from",
            "b", "Integer to subtract"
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
            int result = a - b;

            // Return success result
            return McpToolResult.success(result);

        } catch (McpException e) {
            // Return error result with simple message
            return McpToolResult.error(e.getMessage());
        } catch (Exception e) {
            // Handle unexpected errors
            return McpToolResult.error("An error occurred during subtraction");
        }
    }
}