package ru.petproject.service;

import java.util.Scanner;

/**
* Вывод главного меню.
*/
public class MenuService {
    public static void printMenu(){
        System.out.println("1. Создать заметку");
        System.out.println("2. Просмотреть сохранённые заметки");
        System.out.println("3. Открыть заметку по индексу");
        System.out.println("0. Выход");
    }

    /**
     * Бесконечный цикл и свитч.
     */
    public static void processInput() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            printMenu();
            int userInput = scanner.nextInt();
            switch (userInput) {
                case 1 -> {
                    //Создаем заметку
                    //Note createdNote = MenuUtils.newNote();
                    //NoteService.add(createdNote);
                    System.out.println("Создание заметки.");
                    NoteService.addNote();
                }
                case 2 -> {
                    //Просмотреть сохраненные заметки (непонятно что выводится и не понятно конкретно, что выводить нужно)
                    System.out.println(NoteService.notes);

                }
                case 3 -> {
                    //Открыть заметку по индексу (переделать, сейчас выводится созданная)
                    System.out.println(NoteService.notes[NoteService.notes.length-1]);
                }
                case 0 -> {
                    // Выход
                    System.out.println("Выход из программы.");
                    return;
                }
                default -> System.out.println("Некорректный ввод. Попробуйте снова.");
            }
        }
    }
}
