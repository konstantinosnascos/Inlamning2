package com.example.service;

import com.example.model.Candidate;

public class CandidateValidator {

    // RegEx: Endast bokstäver (svenska stöds), mellanslag och bindestreck
    private static final String NAME_PATTERN = "^[a-zA-ZåäöÅÄÖ\\s\\-]+$";

    public boolean isValid(Candidate candidate) {
        if (candidate == null) return false;
        if (!isValidName(candidate.getFirstName())) return false;
        if (!isValidName(candidate.getLastName())) return false;
        if (candidate.getAge() <= 0) return false;
        if (candidate.getIndustry() == null || candidate.getIndustry().trim().isEmpty()) return false;
        if (candidate.getExperienceYears() < 0) return false;
        return true;
    }

    private boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) return false;
        return name.trim().matches(NAME_PATTERN);
    }

    public void validateCandidateData(Candidate candidate) throws IllegalArgumentException {
        if (!isValid(candidate)) {
            throw new IllegalArgumentException("Ogiltig kandidatdata: " + candidate);
        }
    }
}