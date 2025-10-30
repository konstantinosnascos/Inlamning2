package com.example.util;

import java.util.NoSuchElementException;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InputHelper {
    private final Scanner scanner;
    private static final Logger logger = LoggerFactory.getLogger(InputHelper.class);

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    public int getInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                if (scanner.hasNextInt()) {
                    int value = scanner.nextInt();
                    scanner.nextLine(); // rensa buffer
                    logger.info("Användaren matade in heltalet: {}", value);
                    return value;
                } else {
                    String invalidInput = scanner.next();
                    System.out.println("Ogiltig inmatning. Vänligen ange ett heltal.");
                    logger.warn("Ogiltig inmatning för heltal: '{}'", invalidInput);
                }
            } catch (NoSuchElementException e) {
                System.out.println("Inmatningen avbröts (ingen input tillgänglig).");
                logger.error("NoSuchElementException vid läsning av heltal", e);
                throw new RuntimeException("Inmatningsflödet är stängt eller oåtkomligt.", e);
            } catch (IllegalStateException e) {
                System.out.println("Scanner är stängd eller otillgänglig.");
                logger.error("Scanner är i ogiltigt tillstånd", e);
                throw new RuntimeException("Scanner kan inte användas.", e);
            }
        }
    }

    /**
     * Läser in ett flyttal (double) från användaren. Accepterar både komma och punkt.
     * @param prompt Meddelande som visas till användaren
     * @return Ett giltigt flyttal
     */
    public double getDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim().replace(',', '.'); // stöd för komma
                double value = Double.parseDouble(input);
                logger.info("Användaren matade in flyttalet: {}", value);
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ogiltig inmatning. Vänligen ange ett nummer (använd punkt eller komma för decimal).");
                logger.warn("Ogiltig inmatning för flyttal: {}", scanner);
            } catch (NoSuchElementException e) {
                System.out.println("Inmatningen avbröts.");
                logger.error("NoSuchElementException vid läsning av double", e);
                throw new RuntimeException("Inmatningsflödet är stängt.", e);
            } catch (IllegalStateException e) {
                System.out.println("Scanner är stängd.");
                logger.error("Scanner är i ogiltigt tillstånd", e);
                throw new RuntimeException("Scanner kan inte användas.", e);
            }
        }
    }

    /**
     * Läser in en textsträng. Inmatningen får inte vara tom.
     * @param prompt Meddelande som visas till användaren
     * @return En icke-tom sträng
     */
    public String getString(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                if (!input.isEmpty()) {
                    logger.info("Användaren matade in strängen: '{}'", input);
                    return input;
                } else {
                    System.out.println("Inmatningen får inte vara tom. Försök igen.");
                    logger.warn("Användaren angav tom eller blank sträng.");
                }
            } catch (NoSuchElementException e) {
                System.out.println("Inmatningen avbröts.");
                logger.error("NoSuchElementException vid läsning av sträng", e);
                throw new RuntimeException("Inmatningsflödet är stängt.", e);
            } catch (IllegalStateException e) {
                System.out.println("Scanner är stängd.");
                logger.error("Scanner är i ogiltigt tillstånd", e);
                throw new RuntimeException("Scanner kan inte användas.", e);
            }
        }
    }
}