package org.example.SistemGestionCourse.main;

import org.example.SistemGestionCourse.presentation.console.MainMenu;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            MainMenu mainMenu = new MainMenu(scanner);
            mainMenu.run();
        }
    }
}