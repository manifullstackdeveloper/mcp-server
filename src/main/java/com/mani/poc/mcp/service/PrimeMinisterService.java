package com.mani.poc.mcp.service;

import com.mani.poc.mcp.pojo.PrimeMinister;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PrimeMinisterService {

    private static final Logger log = LoggerFactory.getLogger(PrimeMinisterService.class);
    private List<PrimeMinister> primeMinisters = new ArrayList<>();

    @Tool(name = "get_all_pms", description = "Get a list of prime ministers")
    public List<PrimeMinister> getCourses() {
        return primeMinisters;
    }

    @Tool(name = "get_a_pm", description = "Get a prime minister by country name")
    public PrimeMinister getCourse(String country) {
        return primeMinisters.stream()
                .filter(course -> course.country().equals(country))
                .findFirst()
                .orElse(null);
    }

    @Tool(name = "search_pms", description = "Search prime minister by containing a keyword")
    public List<PrimeMinister> searchCourses(String keyword) {
        return primeMinisters.stream()
                .filter(course -> course.country().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    @PostConstruct
    public void init() {
        primeMinisters.addAll(List.of(
                new PrimeMinister("India", "Narendra Modi"),
                new PrimeMinister("USA", "Donald Trump"),
                new PrimeMinister("UK", "Rishi Sunak"),
                new PrimeMinister("Canada", "Justin Trudeau"),
                new PrimeMinister("Australia", "Anthony Albanese"),
                new PrimeMinister("Germany", "Olaf Scholz")

        ));
    }
}
