package com.example;

import com.example.model.Candidate;
import com.example.service.CandidateValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CandidateValidatorTest {

    private final CandidateValidator validator = new CandidateValidator();

    @Test
    void isValid_ShouldReturnFalse_WhenFirstNameStartsWithSpecialChar() {
        Candidate candidate = new Candidate("@kostas", "Nascos", 35, "IT", 2.0);
        assertFalse(validator.isValid(candidate));
    }

    @Test
    void isValid_ShouldReturnFalse_WhenFirstNameIsNumeric() {
        Candidate candidate = new Candidate("1234", "Smith", 30, "HR", 5);
        assertFalse(validator.isValid(candidate));
    }

    @Test
    void isValid_ShouldReturnTrue_WhenNameHasHyphenOrSpace() {
        Candidate candidate = new Candidate("Anna-Maria", "van der Berg", 28, "IT", 3);
        assertTrue(validator.isValid(candidate));
    }
}