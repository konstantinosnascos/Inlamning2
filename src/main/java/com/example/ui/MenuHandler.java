package com.example.ui;

import com.example.model.Candidate;
import com.example.util.InputHelper;
import com.example.filters.ExperienceFilter;
import com.example.filters.IndustryFilter;
import com.example.service.CandidateService;

import java.util.List;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MenuHandler {
    private final CandidateService candidateService;
    private final InputHelper inputHelper;
    private static final Logger logger = LoggerFactory.getLogger(MenuHandler.class);

    public MenuHandler(Scanner scanner, CandidateService candidateService) {
        this.candidateService = candidateService;
        this.inputHelper = new InputHelper(scanner);
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\n--- Rekryteringsmeny ---");
            System.out.println("1. Lägg till kandidat");
            System.out.println("2. Ta bort kandidat");
            System.out.println("3. Visa alla kandidater");
            System.out.println("4. Filtrera på bransch");
            System.out.println("5. Filtrera på erfarenhet(år)");
            System.out.println("6. Sortera efter förnamn");
            System.out.println("0. Avsluta");

            int choice = inputHelper.getInt("Välj ett alternativ: ");

            switch (choice) {
                case 1 -> handleAddCandidate();
                case 2 -> handleRemoveCandidate();
                case 3 -> handleDisplayAll();
                case 4 -> handleFilterByIndustry();
                case 5 -> handleFilterByExperience();
                case 6 -> handleSortByName();
                case 0 -> {
                    System.out.println("Avslutar programmet...");
                    return;
                }
                default -> System.out.println("Ogiltigt val, försök igen.");
            }
        }
    }

    private void handleAddCandidate() {
        String firstName = inputHelper.getString("Förnamn: ");
        String lastName = inputHelper.getString("Efternamn: ");
        int age = inputHelper.getInt("Ålder: ");
        String industry = inputHelper.getString("Bransch: ");
        double experienceYears = inputHelper.getDouble("År erfarenhet: ");

        try {
            Candidate candidate = new Candidate(firstName, lastName, age, industry, experienceYears);
            candidateService.addCandidate(candidate);
            logger.info("Kandidat tillagd: {}", candidate);
        } catch (IllegalArgumentException e) {
            logger.info("Kunde inte lägga till kandidat: {}", e.getMessage());
        }
    }

    private void handleRemoveCandidate() {
        String  firstName = inputHelper.getString("Skriv förnamn på kandidat att ta bort: ");
        String lastName = inputHelper.getString("Skriv efternamn: ");

        List<Candidate> foundCandidate = candidateService.getAllCandidates().stream()
                .filter(c -> c.getFirstName().equalsIgnoreCase(firstName) &&
                        c.getLastName().equalsIgnoreCase(lastName))
                .toList();

        if (foundCandidate.isEmpty())
        {
            logger.info("Kandidaten hittades inte för borttagning");
            return;
        }
        Candidate candidate = foundCandidate.get(0);
        boolean removed = candidateService.removeCandidate(candidate);
        if (removed)
        {
            logger.info("Kandidaten togs bort");
        } else
        {
            logger.info("Kandidaten togs inte bort");
        }
    }

    private void handleDisplayAll() {
        List<Candidate> candidates = candidateService.getAllCandidates();
        if (candidates.isEmpty()) {
            logger.info("Inga kandidater hittades.");
        } else {
            candidates.forEach(System.out::println);
        }
    }

    private void handleFilterByIndustry() {
        String industry = inputHelper.getString("Ange bransch att filtrera på: ");
        List<Candidate> filtered = candidateService.filterCandidates(new IndustryFilter(industry));
        if (filtered == null || filtered.isEmpty()) {
            logger.info("Inga kandidater hittades i branschen '" + industry + "'.");
        } else {
            filtered.forEach(System.out::println);
        }
    }

    private void handleFilterByExperience() {
        double years = inputHelper.getDouble("Ange minimum år erfarenhet: ");
        List<Candidate> filtered = candidateService.filterCandidates(new ExperienceFilter(years));
        if (filtered == null || filtered.isEmpty()) {
            logger.info("Inga kandidater med minst " + years + " år erfarenhet.");
        } else {
            filtered.forEach(System.out::println);
        }
    }

    private void handleSortByName() {
        List<Candidate> sorted = candidateService.getAllCandidates().stream()
                .sorted((a, b) -> a.getFirstName().compareToIgnoreCase(b.getFirstName()))
                .toList();
        if (sorted.isEmpty()) {
            logger.info("Inga kandidater att sortera.");
        } else {
            sorted.forEach(System.out::println);
        }
    }
}