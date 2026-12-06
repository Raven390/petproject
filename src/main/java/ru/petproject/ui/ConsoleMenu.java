package ru.petproject.ui;

import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println(MENU);
            int menu = readInt(PROMPT);
            switch (menu) {
                case 1 -> System.out.println(NOT_RELEASED_MESSAGE);
                case 2 -> System.out.println(NOT_RELEASED_MESSAGE);
                case 3 -> System.out.println(NOT_RELEASED_MESSAGE);
                case 4 -> System.out.println(NOT_RELEASED_MESSAGE);
                case 0 -> {
                    System.out.println(EXIT_MESSAGE);
                    return;
                }
                default -> System.out.println(UNKNOWN_MESSAGE);
            }


        }
    }

    private static final String PROMPT = "Выберите пункт: ";
    private static final String NOT_RELEASED_MESSAGE = "Пока не реализовано.";
    private static final String EXIT_MESSAGE = "Выход из программы.";
    private static final String UNKNOWN_MESSAGE = "Нет такого пункта меню.";
    private static final String INCORRECT_NUMBER_MESSAGE = "Пожалуйста, введите корректное ЧИСЛО.";

    private static final String MENU = """
        1. Создать заметку
        2. Список заметок
        3. Открыть заметку
        4. Удалить заметку
        0. Выход""";



    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }


    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(INCORRECT_NUMBER_MESSAGE);
            }
        }
    }


}
