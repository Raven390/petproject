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

    @Test
    void validIndexZero() {
        // Arrange + Act
        NoteService noteService = new NoteService();
        // Assert
        assertFalse(noteService.isValidIndex(0));
    }

    @Test
    void validIndexThree() {
        NoteService noteService = new NoteService();
        noteService.addNote(new Note("A", ""));
        noteService.addNote(new Note("B", ""));
        noteService.addNote(new Note("C", ""));
        //Assert
        assertFalse(noteService.isValidIndex(-1));
        assertTrue(noteService.isValidIndex(0));
        assertTrue(noteService.isValidIndex(2));
        assertFalse(noteService.isValidIndex(3));
    }

    @Test
    void getNoteOrder() {
        NoteService noteService = new NoteService();
        for (int i = 0; i < 7; i++) {
            Note note = new Note("%d".formatted(i), "");
            noteService.addNote(note);
            assertSame(noteService.getNote(i), note);
        }
    }

    @Test
    void getNoteOrder2() {
        NoteService noteService = new NoteService();
        for (int i = 0; i < 7; i++) {
            noteService.addNote(new Note("Example", ""));
        }
        int oldSize = noteService.getSize();
        noteService.deleteNote(2);
        assertEquals(oldSize - 1, noteService.getSize());
    }

    @Test
    void getNoteOrder3() {
        NoteService noteService = new NoteService();
        noteService.addNote(new Note("Example", ""));
        Note notDeletedNoteYet = noteService.getNote(0);
        Note deletedNote = noteService.deleteNote(0);
        assertSame(deletedNote, notDeletedNoteYet);
    }

    @Test
    void getNoteOrder4() {
        NoteService noteService = new NoteService();
        Note note = new Note("Example", "");
        noteService.addNote(note);
        noteService.deleteNote(0);
        assertEquals(0, noteService.getSize());
        noteService.addNote(note);
        assertEquals(noteService.getNote(0), note);
    }
}
