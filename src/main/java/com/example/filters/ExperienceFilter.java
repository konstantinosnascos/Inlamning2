package com.example.filters;

import com.example.model.Candidate;

import java.util.List;
import java.util.stream.Collectors;

public class ExperienceFilter implements FilterStrategy {
    private final double minExperience;

    public ExperienceFilter(double minExperience) {
        this.minExperience = minExperience;
    }

    @Override
    public List<Candidate> filter(List<Candidate> candidates) {
        return candidates.stream()
                .filter(c -> c.getExperienceYears() >= minExperience)
                .collect(Collectors.toList());
    }
}