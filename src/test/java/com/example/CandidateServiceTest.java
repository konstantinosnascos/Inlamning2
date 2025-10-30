package com.example;

import com.example.filters.FilterStrategy;
import com.example.model.Candidate;
import com.example.repository.CandidateRepository;
import com.example.service.CandidateService;
import com.example.service.CandidateValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CandidateServiceTest {

    @Mock
    private CandidateRepository candidateRepository;

    @Mock
    private CandidateValidator candidateValidator;

    @InjectMocks
    private CandidateService candidateService;

    private Candidate anna;
    private Candidate bob;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        anna = new Candidate("Anna", "Johansson", 32, "IT", 8);
        bob = new Candidate("Bob", "Nilsson", 28, "HR", 5);
    }

    @Test
    void addCandidate_ShouldCallValidatorAndRepository_WhenCandidateIsValid() {
        // Arrange
        doNothing().when(candidateValidator).validateCandidateData(anna);

        // Act
        candidateService.addCandidate(anna);

        // Assert
        verify(candidateValidator).validateCandidateData(anna);
        verify(candidateRepository).addCandidate(anna);
    }

    @Test
    void addCandidate_ShouldThrowException_WhenCandidateIsInvalid() {
        // Arrange
        Candidate invalid = new Candidate("", "Smith", -5, "", -1);
        doThrow(new IllegalArgumentException("Ogiltig data"))
                .when(candidateValidator).validateCandidateData(invalid);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            candidateService.addCandidate(invalid);
        });

        verify(candidateValidator).validateCandidateData(invalid);
        verify(candidateRepository, never()).addCandidate(invalid); // borde INTE sparas
    }

    @Test
    void getAllCandidates_ShouldReturnListOfCandidates_FromRepository() {
        // Arrange
        List<Candidate> mockList = Arrays.asList(anna, bob);
        when(candidateRepository.getAllCandidates()).thenReturn(mockList);

        // Act
        List<Candidate> result = candidateService.getAllCandidates();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.contains(anna));
        assertTrue(result.contains(bob));
        verify(candidateRepository).getAllCandidates();
    }

    @Test
    void filterCandidates_ShouldUseFilterStrategyCorrectly() {
        // Arrange
        List<Candidate> list = Arrays.asList(anna, bob);
        when(candidateRepository.getAllCandidates()).thenReturn(list);

        FilterStrategy mockStrategy = mock(FilterStrategy.class);
        when(mockStrategy.filter(list)).thenReturn(Arrays.asList(anna)); // bara Anna matchar

        // Act
        List<Candidate> result = candidateService.filterCandidates(mockStrategy);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Anna", result.get(0).getFirstName());
        verify(mockStrategy).filter(list);
    }
}
