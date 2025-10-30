package com.example.repository;

import java.util.ArrayList;
import java.util.List;

import com.example.model.Candidate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CandidateRepository {
    private static final Logger logger = LoggerFactory.getLogger(CandidateRepository.class);
    private final List<Candidate> candidates = new ArrayList<>();

    public void addCandidate(Candidate candidate) {
        candidates.add(candidate);
        logger.info("Kandidat tillagd: {} {}", candidate.getFirstName(), candidate.getLastName());
    }

    public boolean removeCandidate(Candidate candidate) {
        boolean removed = candidates.remove(candidate);
        if (removed) {
            logger.info("Kandidat borttagen: {} {}", candidate.getFirstName(), candidate.getLastName());
        } else {
            logger.warn("Försök att ta bort kandidat som inte fanns: {} {}", candidate.getFirstName(), candidate.getLastName());
        }
        return removed;
    }

    public List<Candidate> getAllCandidates() {
        return new ArrayList<>(candidates);
    }
}