package com.mani.poc.mcp.service;

import com.mani.poc.mcp.pojo.Microservice;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class ServiceCatalogService {

		private static final Logger log = LoggerFactory.getLogger(ServiceCatalogService.class);
		private final List<Microservice> services = new ArrayList<>();

		@Tool(name = "get_all_services", description = "Get a list of all microservices in the catalog")
		public List<Microservice> getAllServices() {
			return services.stream()
					.sorted(Comparator.comparing(Microservice::name))
					.collect(Collectors.toList());
		}

		@Tool(name = "get_service", description = "Get a microservice by name")
		public Microservice getService(String name) {
			if (name == null) {
				return null;
			}
			return services.stream()
					.filter(s -> s.name().equalsIgnoreCase(name))
					.findFirst()
					.orElse(null);
		}

		@Tool(name = "search_services", description = "Search services by keyword in name, description, or tags")
		public List<Microservice> searchServices(String keyword) {
			if (keyword == null || keyword.isBlank()) {
				return List.of();
			}
			final String lower = keyword.toLowerCase(Locale.ROOT);
			return services.stream()
					.filter(s -> s.name().toLowerCase(Locale.ROOT).contains(lower)
							|| s.description().toLowerCase(Locale.ROOT).contains(lower)
							|| s.tags().stream().anyMatch(t -> t.toLowerCase(Locale.ROOT).contains(lower)))
					.sorted(Comparator.comparing(Microservice::name))
					.collect(Collectors.toList());
		}

		@Tool(name = "list_dependencies", description = "List direct dependencies for a given service name")
		public List<String> listDependencies(String name) {
			Microservice svc = getService(name);
			return svc == null ? List.of() : svc.dependencies();
		}

		@Tool(name = "services_by_status", description = "List services filtered by status, e.g., HEALTHY/DEGRADED")
		public List<Microservice> servicesByStatus(String status) {
			if (status == null || status.isBlank()) {
				return List.of();
			}
			final String lower = status.toLowerCase(Locale.ROOT);
			return services.stream()
					.filter(s -> Objects.equals(s.status(), status) || s.status().toLowerCase(Locale.ROOT).contains(lower))
					.sorted(Comparator.comparing(Microservice::name))
					.collect(Collectors.toList());
		}

		@PostConstruct
		public void init() {
			// Sample catalog entries for POC purposes
			services.addAll(List.of(
					new Microservice(
							"auth-service",
							"platform-team",
							"Handles user authentication and token issuance",
							List.of("security", "auth", "jwt"),
							List.of("user-service"),
							"https://github.com/example-org/auth-service",
							"prod",
							"HEALTHY",
							OffsetDateTime.now().minusDays(2).toString()
					),
					new Microservice(
							"payments-service",
							"payments-team",
							"Processes payments and interacts with gateways",
							List.of("payments", "stripe", "settlement"),
							List.of("auth-service", "orders-service"),
							"https://github.com/example-org/payments-service",
							"prod",
							"DEGRADED",
							OffsetDateTime.now().minusHours(12).toString()
					),
					new Microservice(
							"orders-service",
							"commerce-team",
							"Manages order lifecycle and orchestration",
							List.of("orders", "orchestration"),
							List.of("inventory-service", "auth-service"),
							"https://github.com/example-org/orders-service",
							"staging",
							"HEALTHY",
							OffsetDateTime.now().minusDays(1).toString()
					)
			));
			log.info("Initialized Service Catalog with {} services", services.size());
		}
}


