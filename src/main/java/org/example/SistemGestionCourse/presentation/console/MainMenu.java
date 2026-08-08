package org.example.SistemGestionCourse.presentation.console;

import java.util.Scanner;

public class MainMenu {

    private final Scanner scanner;

    public MainMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int option = readOption();
            running = handleOption(option);
        }
        System.out.println("¡Hasta luego!");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("////////// Sistema de Gestión de Cursos //////");
        System.out.println("1. Students");
        System.out.println("2. Courses");
        System.out.println("3. Enrollments");
        System.out.println("0. Exit");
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
            case 1 -> openStudentsMenu();
            case 2 -> openCoursesMenu();
            case 3 -> openEnrollmentsMenu();
            case 0 -> {
                return false;
            }
            default -> System.out.println("Opción inválida, intente nuevamente");
        }
        return true;
    }



    private void openStudentsMenu() {
        new StudentMenu(scanner).run();
    }

    private void openCoursesMenu() {
        new CourseMenu(scanner).run();
    }

    private void openEnrollmentsMenu() {
        new EnrollmentMenu(scanner).run();
    }
}