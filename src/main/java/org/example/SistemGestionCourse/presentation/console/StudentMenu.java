package org.example.SistemGestionCourse.presentation.console;

import java.util.Scanner;

public class StudentMenu {

    private final Scanner scanner;

    public StudentMenu(Scanner scanner) {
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
        System.out.println("--- Students ----");
        System.out.println("1. Create");
        System.out.println("2. Find By Id");
        System.out.println("3. List All");
        System.out.println("4. Update");
        System.out.println("5. Delete");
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
            case 1 -> create();
            case 2 -> findById();
            case 3 -> listAll();
            case 4 -> update();
            case 5 -> delete();
            case 0 -> {
                return false;
            }
            default -> System.out.println("Opción inválida, intente nuevamente.");
        }
        return true;
    }




    private void create() {
        System.out.println("--- Create Student (pendiente de implementar) --");
    }

    private void findById() {
        System.out.println("--- Find Student By Id (pendiente de implementar) --");
    }

    private void listAll() {
        System.out.println("--- List All Students (pendiente de implementar) ---");
    }

    private void update() {
        System.out.println("-- Update Student (pendiente de implementar) ---");
    }

    private void delete() {
        System.out.println("--- Delete Student (pendiente de implementar) ---");
    }
}