package com.github.instantmessaging.mcpaddition.tools;

import com.github.instantmessaging.mcpaddition.exception.McpException;
import com.github.instantmessaging.mcpaddition.model.McpToolResult;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Tool for dividing two integers (integer division)
 */
@Component
public class DivisionTool extends ArithmeticTool {

    @Override
    public String getName() {
        return "divide";
    }

    @Override
    public String getDescription() {
        return "Divides the first integer by the second (integer division)";
    }

    @Override
    public Map<String, Object> getInputSchema() {
        return createTwoIntegerSchema(
            "dividend", "Integer to be divided",
            "divisor", "Integer to divide by"
        );
    }

    @Override
    public McpToolResult execute(Map<String, Object> arguments) {
        try {
            // Validate inputs
            validateIntegerInputs(arguments, "dividend", "divisor");

            // Extract values
            int dividend = getIntegerValue(arguments, "dividend");
            int divisor = getIntegerValue(arguments, "divisor");

            // Check for division by zero
            if (divisor == 0) {
                return McpToolResult.error("Division by zero is not allowed");
            }

            // Perform calculation (integer division)
            int result = dividend / divisor;

            // Return success result
            return McpToolResult.success(result);

        } catch (McpException e) {
            // Return error result with simple message
            return McpToolResult.error(e.getMessage());
        } catch (Exception e) {
            // Handle unexpected errors
            return McpToolResult.error("An error occurred during division");
        }
    }
}