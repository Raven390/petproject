package ru.petproject.ui;

import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            printMenu();
            Integer menu = readInt("Выберите пункт: ");
            switch (menu) {
                case 1 -> System.out.println("Пока не реализовано.");
                case 2 -> System.out.println("Пока не реализовано.");
                case 3 -> System.out.println("Пока не реализовано.");
                case 4 -> System.out.println("Пока не реализовано.");
                case 0 -> {
                    System.out.println("Выход из программы.");
                    return;
                }
                default -> System.out.println("Нет такого пункта меню.");
            }


        }
    }


    private void printMenu() {
        System.out.println("1. Создать заметку");
        System.out.println("2. Список заметок");
        System.out.println("3. Открыть заметку");
        System.out.println("4. Удалить заметку");
        System.out.println("0. Выход");
    }


    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }


    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите корректное ЧИСЛО.");
            }
        }
    }


}
