package ru.petproject.service;

import org.junit.jupiter.api.Test;
import ru.petproject.model.Note;

import static org.junit.jupiter.api.Assertions.*;

class NoteServiceTest {
    @Test
    void newService() {
        // Arrange + Act
        NoteService noteService = new NoteService();
        // Assert
        assertEquals(noteService.getSize(), 0);
        assertEquals(noteService.getCapacity(), 3);
    }
    @Test
    void newNote() {
        // Arrange + Act
        NoteService noteService = new NoteService();
        noteService.addNote(new Note("A", ""));
        // Assert
        assertEquals(noteService.getSize(), 1);
        assertEquals(noteService.getCapacity(), 3);
    }
    @Test
    void newFourNote() {
        // Arrange + Act
        NoteService noteService = new NoteService();
        noteService.addNote(new Note("A", ""));
        noteService.addNote(new Note("B", ""));
        noteService.addNote(new Note("C", ""));
        noteService.addNote(new Note("D", ""));

        assertEquals(noteService.getSize(), 4);
        assertEquals(noteService.getCapacity(), 4);
    }
    @Test
    void addNote() {
        // Arrange + Act
        NoteService noteService = new NoteService();
        for (int i = 0; i < 7; i++) {
            noteService.addNote(new Note("A", ""));
        }
        // Assert
        assertEquals(noteService.getSize(), 7);
        assertEquals(noteService.getCapacity(), 9);
    }
}
