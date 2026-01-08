package com.github.instantmessaging.mcpaddition.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Configuration properties for MCP server
 */
@Component
@ConfigurationProperties(prefix = "mcp")
public class McpProperties {

    private Server server = new Server();
    private Tools tools = new Tools();

    public Server getServer() {
        return server;
    }

    public void setServer(Server server) {
        this.server = server;
    }

    public Tools getTools() {
        return tools;
    }

    public void setTools(Tools tools) {
        this.tools = tools;
    }

    public static class Server {
        private boolean enabled = true;
        private String name = "arithmetic-server";
        private String version = "1.0.0";

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getVersion() {
            return version;
        }

        public void setVersion(String version) {
            this.version = version;
        }
    }

    public static class Tools {
        private Arithmetic arithmetic = new Arithmetic();

        public Arithmetic getArithmetic() {
            return arithmetic;
        }

        public void setArithmetic(Arithmetic arithmetic) {
            this.arithmetic = arithmetic;
        }

        public static class Arithmetic {
            private boolean enabled = true;

            public boolean isEnabled() {
                return enabled;
            }

            public void setEnabled(boolean enabled) {
                this.enabled = enabled;
            }
        }
    }
}