package com.example.service;

import java.util.List;

import com.example.model.Candidate;
import com.example.filters.FilterStrategy;
import com.example.repository.CandidateRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CandidateService {
    private final CandidateRepository repository;
    private final CandidateValidator validator;
    private static final Logger logger = LoggerFactory.getLogger(CandidateService.class);

    public CandidateService(CandidateRepository repository, CandidateValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public void addCandidate(Candidate candidate) {
        validator.validateCandidateData(candidate);
        repository.addCandidate(candidate);
        logger.info("Kandidat tillagd: {} {}", candidate.getFirstName(), candidate.getLastName());
    }

    public boolean removeCandidate(Candidate candidate)
    {
        if (candidate == null)
        {
            logger.warn("Försökte ta bort kandidat men lyckades inte.");
            return false;
        }
        return repository.removeCandidate(candidate);
    }

    public List<Candidate> getAllCandidates() {
        return repository.getAllCandidates();
    }

    public List<Candidate> filterCandidates(FilterStrategy strategy) {
        return strategy.filter(repository.getAllCandidates());
    }
}