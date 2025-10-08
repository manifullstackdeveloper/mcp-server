package com.mani.poc.mcp;

import com.mani.poc.mcp.service.PrimeMinisterService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class McpApplication {

		public static void main(String[] args) {
			SpringApplication.run(McpApplication.class, args);
		}

		@Bean
		public List<ToolCallback> danTools(PrimeMinisterService primeMinisterService) {
			return List.of(ToolCallbacks.from(primeMinisterService));
		}
	}