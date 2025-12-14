package com.repana.mcpspring;

import com.repana.mcpspring.tools.SellerAccountTools;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.ai.tool.ToolCallbackProvider;


@SpringBootApplication
public class McpSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpSpringApplication.class, args);
    }

    @Bean
    public ToolCallbackProvider toolCallbackProvider(SellerAccountTools sellerAccountTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(sellerAccountTools)
                .build();
    }

}
