package ru.petproject.ui;

import ru.petproject.model.Note;
import ru.petproject.service.NoteService;

import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final NoteService noteService;
    // 1. Просят пользователя что-то ввести
    private static final String PROMPT_MAIN_MENU = "\nВыберите пункт: ";
    private static final String PROMPT_TITLE = "Название: ";
    private static final String PROMPT_CONTENT = "Текст: ";
    private static final String PROMPT_INDEX = "Индекс заметки: ";
    private static final String PROMPT_NEW_TITLE = "\nНовое название (Enter — оставить как есть): ";
    private static final String PROMPT_NEW_CONTENT = "Новый текст (Enter — оставить как есть): \n";
    private static final String PROMPT_QUERY = "Что ищем: ";

    // 2. Информационные
    private static final String INFO_MENU = """
        \n1. Создать заметку
        2. Список заметок
        3. Открыть заметку
        4. Удалить заметку
        5. Редактировать заметку
        6. Найти заметку
        7. Статистика
        0. Выход""";
    private static final String INFO_EXIT = "Выход из программы.";
    private static final String INFO_NOTE_CREATED = "Заметка создана, индекс: %d";
    private static final String INFO_NOTE_UPLOADED = "Заметка обновлена.";
    private static final String INFO_NOTE_DELETED = "Заметка «%s» удалена";
    private static final String INFO_OUTPUT_NOTE = "\nЗаметка %s \n%s";
    private static final String INFO_CURRENT_NOTE = "\nТекущая заметка:\nНазвание: %s\nТекст: \n%s";
    private static final String INFO_NOTE_LIST_ITEM = "[%d] %s";
    private static final String INFO_NO_NOTES = "Заметок пока нет.";
    private static final String INFO_NOTHING_FOUND = "Ничего не найдено.";
    private static final String INFO_NOTES_ANALYSYS = """
        Всего заметок: %d
        Пустых заметок: %d
        Самая длинная: "%s" (%d символов)
        """;
    // 3. Сообщения об ошибках
    private static final String ERROR_UNKNOWN_MENU_ITEM = "Нет такого пункта меню.";
    private static final String ERROR_INVALID_NUMBER = "Пожалуйста, введите корректное ЧИСЛО.";
    private static final String ERROR_EMPTY_TITLE = "Название не может быть пустым.";
    private static final String ERROR_EMPTY_QUERY = "Запрос не может быть пустым.";
    private static final String ERROR_INDEX_NOT_FOUND = "Ошибка: заметки с индексом %d не существует.";

    public ConsoleMenu(NoteService noteService) {
        this.noteService = noteService;
    }

    public void run() {
        while (true) {
            System.out.println(INFO_MENU);
            int parsedInput = readInt(PROMPT_MAIN_MENU);
            switch (parsedInput) {
                case 1 -> {
                    String newNoteTitle = readLine(PROMPT_TITLE);
                    if (newNoteTitle.isEmpty()) {
                        System.out.println(ERROR_EMPTY_TITLE);
                        break;
                    }
                    String newNoteContent = readLine(PROMPT_CONTENT);
                    Note note = new Note(newNoteTitle, newNoteContent);
                    noteService.addNote(note);
                    System.out.println(INFO_NOTE_CREATED.formatted(noteService.getSize() - 1));
                }

                case 2 -> {
                    for (int i = 0; i < noteService.getSize(); i++) {
                        Note note = noteService.getNote(i);
                        System.out.println(INFO_NOTE_LIST_ITEM.formatted(i, note.getTitle()));
                    }
                    if (noteService.getSize() <= 0) {
                        System.out.println(INFO_NO_NOTES);
                    }
                }

                case 3 -> {
                    int parsedIndex = readInt(PROMPT_INDEX);
                    if (!noteService.isValidIndex(parsedIndex)) {
                        System.out.println(ERROR_INDEX_NOT_FOUND.formatted(parsedIndex));
                        break;
                    }
                    Note note = noteService.getNote(parsedIndex);
                    String text = INFO_OUTPUT_NOTE.formatted(parsedIndex, note);
                    System.out.println(text);
                }
                case 4 -> {
                    int parsedIndex = readInt(PROMPT_INDEX);
                    if (!noteService.isValidIndex(parsedIndex)) {
                        System.out.println(ERROR_INDEX_NOT_FOUND.formatted(parsedIndex));
                        break;
                    }
                    Note note = noteService.getNote(parsedIndex);
                    noteService.deleteNote(parsedIndex);
                    System.out.println(INFO_NOTE_DELETED.formatted(note.getTitle()));
                }
                case 5 -> {
                    int parsedIndex = readInt(PROMPT_INDEX);
                    if (!noteService.isValidIndex(parsedIndex)) {
                        System.out.println(ERROR_INDEX_NOT_FOUND.formatted(parsedIndex));
                        break;
                    }
                    Note note = noteService.getNote(parsedIndex);
                    System.out.println(INFO_CURRENT_NOTE.formatted(note.getTitle(), note.getContent()));
                    String newTitle = readLine(PROMPT_NEW_TITLE);
                    String newContent = readLine(PROMPT_NEW_CONTENT);
                    noteService.editNote(parsedIndex, newTitle, newContent);
                    System.out.println(INFO_NOTE_UPLOADED);
                }
                case 6 -> {
                    String query = readLine(PROMPT_QUERY);
                    if (query.isEmpty()) {
                        System.out.print(ERROR_EMPTY_QUERY);
                        break;
                    }
                    int[] found = noteService.findByTitleSingleLoop(query);
                    if (found.length == 0) {
                        System.out.print(INFO_NOTHING_FOUND);
                        break;
                    }
                    for (int i = 0; i < found.length; i++) {
                        Note note = noteService.getNote(found[i]);
                        System.out.println(INFO_NOTE_LIST_ITEM.formatted(found[i], note.getTitle()));
                    }
                }
                case 7 -> {
                    if (noteService.getSize() <= 0) {
                        System.out.println(INFO_NO_NOTES);
                        break;
                    }
                    int countEmptyNotes = noteService.countEmptyNotes();
                    Note longestNote = noteService.findLongestNote();
                    int longestNoteLength = longestNote.getContent().length();
                    System.out.println(INFO_NOTES_ANALYSYS.formatted(noteService.getSize(), countEmptyNotes, longestNote.getTitle(), longestNoteLength));
                }
                case 0 -> {
                    System.out.println(INFO_EXIT);
                    return;
                }
                default -> System.out.println(ERROR_UNKNOWN_MENU_ITEM);
            }


        }
    }


    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().strip();
    }


    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine().strip();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(ERROR_INVALID_NUMBER);
            }
        }
    }


}
