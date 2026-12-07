package ru.petproject.ui;

import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
    private static final String PROMPT_USER_INPUT_MAIN_MENU = "Выберите пункт: ";
    private static final String MESSAGE_MAIN_MENU_NOT_RELEASED = "Пока не реализовано.";
    private static final String MESSAGE_MAIN_MENU_EXIT = "Выход из программы.";
    private static final String MESSAGE_USER_INPUT_UNKNOWN = "Нет такого пункта меню.";
    private static final String MESSAGE_USER_INPUT_INCORRECT = "Пожалуйста, введите корректное ЧИСЛО.";
    private static final String MENU = """
        1. Создать заметку
        2. Список заметок
        3. Открыть заметку
        4. Удалить заметку
        0. Выход""";

    public void run() {
        while (true) {
            System.out.println(MENU);
            int parsedInput = readInt(PROMPT_USER_INPUT_MAIN_MENU);
            switch (parsedInput) {
                case 1 -> System.out.println(MESSAGE_MAIN_MENU_NOT_RELEASED);
                case 2 -> System.out.println(MESSAGE_MAIN_MENU_NOT_RELEASED);
                case 3 -> System.out.println(MESSAGE_MAIN_MENU_NOT_RELEASED);
                case 4 -> System.out.println(MESSAGE_MAIN_MENU_NOT_RELEASED);
                case 0 -> {
                    System.out.println(MESSAGE_MAIN_MENU_EXIT);
                    return;
                }
                default -> System.out.println(MESSAGE_USER_INPUT_UNKNOWN);
            }


        }
    }


    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }


    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine().strip();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(MESSAGE_USER_INPUT_INCORRECT);
            }
        }
    }


}
