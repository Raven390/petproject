package ru.petproject.ui;

import ru.petproject.model.Note;
import ru.petproject.service.NoteService;

import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final NoteService noteService;
    private static final String PROMPT_USER_INPUT_MAIN_MENU = "Выберите пункт: ";
    private static final String MESSAGE_MAIN_MENU_NOT_RELEASED = "Пока не реализовано.";
    private static final String MESSAGE_MAIN_MENU_EXIT = "Выход из программы.";
    private static final String MESSAGE_USER_INPUT_UNKNOWN = "Нет такого пункта меню.";
    private static final String MESSAGE_USER_INPUT_INCORRECT_INT = "Пожалуйста, введите корректное ЧИСЛО.";
    private static final String MESSAGE_USER_INPUT_INCORRECT_STRING = "Название не может быть пустым.";
    private static final String MESSAGE_USER_INPUT_TITLE = "Название: ";
    private static final String MESSAGE_USER_INPUT_CONTENT = "Текст: ";
    private static final String MESSAGE_USER_INPUT_NOTE_CREATED = "Заметка создана, индекс: %d";
    private static final String MENU = """
        1. Создать заметку
        2. Список заметок
        3. Открыть заметку
        4. Удалить заметку
        0. Выход""";
    private static final String MESSAGE_OUTPUT_NOTE = """
        Заметка %s \n%s
        """;
    private static final String MESSAGE_USER_INPUT_EMPTY_NOTES = "Заметок пока нет.";
    private static final String MESSAGE_USER_INPUT_INDEX = "Индекс заметки: ";
    private static final String MESSAGE_USER_INPUT_INDEX_ERROR = "Ошибка: заметки с индексом %d не существует.";
    private static final String MESSAGE_USER_INPUT_NOTE_DELETED = "Заметка «%s» удалена";

    public ConsoleMenu(NoteService noteService) {
        this.noteService = noteService;
    }

    public void run() {
        while (true) {
            System.out.println(MENU);
            int parsedInput = readInt(PROMPT_USER_INPUT_MAIN_MENU);
            switch (parsedInput) {
                case 1 -> {
                    String newNoteTitle = readLine(MESSAGE_USER_INPUT_TITLE).strip();
                    if (newNoteTitle.isEmpty()) {
                        System.out.println(MESSAGE_USER_INPUT_INCORRECT_STRING);
                        break;
                    }
                    String newNoteContent = readLine(MESSAGE_USER_INPUT_CONTENT).strip();
                    Note note = new Note(newNoteTitle, newNoteContent);
                    noteService.addNote(note);
                    System.out.println(MESSAGE_USER_INPUT_NOTE_CREATED.formatted(noteService.getSize() - 1));
                }

                case 2 -> {
                    for (int i = 0; i < noteService.getSize(); i++) {
                        Note note = noteService.getNote(i);
                        System.out.print("[" + i + "] ");
                        System.out.println(note.getTitle());
                    }
                    if (noteService.getSize() <= 0) {
                        System.out.println(MESSAGE_USER_INPUT_EMPTY_NOTES);
                    }
                }

                case 3 -> {
                    int parsedIndex = readInt(MESSAGE_USER_INPUT_INDEX);
                    if (!noteService.isValidIndex(parsedIndex)) {
                        System.out.println(MESSAGE_USER_INPUT_INDEX_ERROR.formatted(parsedIndex));
                        break;
                    }
                    Note note = noteService.getNote(parsedIndex);
                    String text = MESSAGE_OUTPUT_NOTE.formatted(parsedIndex, note);
                    System.out.println(text);
                }
                case 4 -> {
                    int parsedIndex = readInt(MESSAGE_USER_INPUT_INDEX);
                    if (!noteService.isValidIndex(parsedIndex)) {
                        System.out.println(MESSAGE_USER_INPUT_INDEX_ERROR.formatted(parsedIndex));
                        break;
                    }
                    Note note = noteService.getNote(parsedIndex);
                    noteService.deleteNote(parsedIndex);
                    System.out.println(MESSAGE_USER_INPUT_NOTE_DELETED.formatted(note.getTitle()));
                }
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
                System.out.println(MESSAGE_USER_INPUT_INCORRECT_INT);
            }
        }
    }


}
