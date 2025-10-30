package com.example.app;

import com.example.model.Candidate;
import com.example.repository.CandidateRepository;
import com.example.service.CandidateService;
import com.example.service.CandidateValidator;
import com.example.ui.MenuHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Application {
    private final java.util.Scanner scanner = new java.util.Scanner(System.in);
    private final CandidateRepository candidateRepository = new CandidateRepository();
    private final CandidateService candidateService;
    private final CandidateValidator candidateValidator = new CandidateValidator();
    private final MenuHandler menuHandler;
    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    public Application() {
        this.candidateService = new CandidateService(candidateRepository, candidateValidator);

        try {
            candidateService.addCandidate(new Candidate("Anna", "Johansson", 32, "IT", 8));
            candidateService.addCandidate(new Candidate("Bob", "Nilsson", 28, "HR", 5));
            candidateService.addCandidate(new Candidate("Clara", "Andersson", 35, "IT", 10));
            candidateService.addCandidate(new Candidate("David", "Karlsson", 40, "Ekonomi", 12));
            candidateService.addCandidate(new Candidate("Eva", "Larsson", 29, "IT", 6));

            logger.info("Testdata: 5 kandidater har lagts till för snabb testning.");
        } catch (Exception e) {
            System.out.println("Ett fel uppstod vid inläsning av testdata: " + e.getMessage());
            logger.error("Fel vid initialisering av testkandidater", e);
        }

        this.menuHandler = new MenuHandler(scanner, candidateService);
    }

    public void run() {
        logger.info("Applikationen startar – menyn visas.");
        menuHandler.displayMenu();
        scanner.close();
        logger.info("Programmet avslutas. Scanner stängd.");
    }
}