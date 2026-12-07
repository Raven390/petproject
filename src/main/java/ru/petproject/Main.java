package ru.petproject;

import ru.petproject.service.NoteService;
import ru.petproject.ui.ConsoleMenu;

public class Main {
    public static void main(String[] args) {
        NoteService noteService = new NoteService();
        new ConsoleMenu(noteService).run();
    }
}
