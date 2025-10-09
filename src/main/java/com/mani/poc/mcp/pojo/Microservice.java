package com.mani.poc.mcp.pojo;

import java.util.List;

public record Microservice(
		String name,
		String owner,
		String description,
		List<String> tags,
		List<String> dependencies,
		String repoUrl,
		String environment,
		String status,
		String lastDeployedAt
) {}


