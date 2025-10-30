package com.example.filters;

import com.example.model.Candidate;

import java.util.List;
import java.util.stream.Collectors;

public class IndustryFilter implements FilterStrategy {
    private final String industry;

    public IndustryFilter(String industry) {
        this.industry = industry;
    }

    @Override
    public List<Candidate> filter(List<Candidate> candidates) {
        return candidates.stream()
                .filter(c -> c.getIndustry() != null)
                .filter(c -> c.getIndustry().trim().equalsIgnoreCase(industry.trim()))
                .collect(Collectors.toList());
    }
}