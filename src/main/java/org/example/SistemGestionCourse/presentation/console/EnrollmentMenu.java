package org.example.SistemGestionCourse.presentation.console;

import java.util.Scanner;

public class EnrollmentMenu {

    private final Scanner scanner;

    public EnrollmentMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void run() {
        boolean inMenu = true;
        while (inMenu) {
            printMenu();
            int option = readOption();
            inMenu = handleOption(option);
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("----- Enrollments -----");
        System.out.println("1. Create Enrollment");
        System.out.println("2. Find By Id");
        System.out.println("3. List All");
        System.out.println("4. Cancel Enrollment");
        System.out.println("5. Delete Enrollment");
        System.out.println("0. Back");
        System.out.print("Seleccione una opción: ");
    }

    private int readOption() {
        String input = scanner.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private boolean handleOption(int option) {
        switch (option) {
            case 1 -> createEnrollment();
            case 2 -> findById();
            case 3 -> listAll();
            case 4 -> cancelEnrollment();
            case 5 -> deleteEnrollment();
            case 0 -> {
                return false;
            }
            default -> System.out.println("Opción inválida, intente nuevamente.");
        }
        return true;
    }




    private void createEnrollment() {
        System.out.println("--- Create Enrollment (pendiente de implementar) ---");
    }

    private void findById() {
        System.out.println("--- Find Enrollment By Id (pendiente de implementar) ---");
    }

    private void listAll() {
        System.out.println("--- List All Enrollments (pendiente de implementar) ---");
    }

    private void cancelEnrollment() {
        System.out.println("--- Cancel Enrollment (pendiente de implementar) ---");
    }

    private void deleteEnrollment() {
        System.out.println("--- Delete Enrollment (pendiente de implementar) ---");
    }
}