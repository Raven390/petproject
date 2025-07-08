package ru.petproject.service;

import ru.petproject.model.Note;

import java.time.LocalDateTime;
import java.util.Scanner;

public class NoteService {
    static Note[] notes = new Note [3];

    public NoteService(Note[] notes) {
        this.notes = notes;
    }

    public Note[] getNotes() {
        return notes;
    }
    public void setNotes(Note[] notes) {
        this.notes = notes;
    }

    public static void addNote() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите название заметки:");
        String newTitle = scanner.nextLine();
        System.out.println("Место для ввода заметки(1 строка):");
        String newContent = scanner.nextLine();
        LocalDateTime newCreatedAt = LocalDateTime.now();
        notes[notes.length-1] = new Note(newTitle, newContent, newCreatedAt);
        System.out.println("Заметка добавлена.");
    }

}
