package com.example.filters;

import com.example.model.Candidate;

import java.util.List;

public interface FilterStrategy {
    List<Candidate> filter(List<Candidate> candidates);
}