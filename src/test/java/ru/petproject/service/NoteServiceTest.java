package ru.petproject.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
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
    void deleteNoteSize() {
        NoteService noteService = new NoteService();
        for (int i = 0; i < 7; i++) {
            noteService.addNote(new Note("Example", ""));
        }
        int oldSize = noteService.getSize();
        noteService.deleteNote(2);
        assertEquals(oldSize - 1, noteService.getSize());
    }

    @Test
    void deleteNoteReturnsNote() {
        NoteService noteService = new NoteService();
        noteService.addNote(new Note("Example", ""));
        Note notDeletedNoteYet = noteService.getNote(0);
        Note deletedNote = noteService.deleteNote(0);
        assertSame(deletedNote, notDeletedNoteYet);
    }

    @Test
    void addAfterDelete() {
        NoteService noteService = new NoteService();
        Note note = new Note("Example", "");
        noteService.addNote(note);
        noteService.deleteNote(0);
        assertEquals(0, noteService.getSize());
        noteService.addNote(note);
        assertEquals(noteService.getNote(0), note);
    }

    @Test
    void editNoteTitle() {
        NoteService noteService = new NoteService();
        Note note = new Note("Старое", "");
        noteService.addNote(note);
        String oldTitle = note.getTitle();
        String oldContent = note.getContent();
        noteService.editNote(0, "Новое", "");
        String newTitle = note.getTitle();
        String newContent = note.getContent();
        assertNotEquals(oldTitle, newTitle);
        assertEquals(oldContent, newContent);
    }

    @Test
    void editNoteContent() {
        NoteService noteService = new NoteService();
        Note note = new Note("", "Старый контент");
        noteService.addNote(note);
        String oldContent = note.getContent();
        String oldTitle = note.getTitle();
        noteService.editNote(0, "", "Новый текст");
        String newContent = note.getContent();
        String newTitle = note.getTitle();
        assertNotEquals(oldContent, newContent);
        assertEquals(oldTitle, newTitle);
    }

    @Test
    void editNoteNoChanges() {
        NoteService noteService = new NoteService();
        Note note = new Note("Название3000", "Контентище5000");
        noteService.addNote(note);
        String oldContent = note.getContent();
        String oldTitle = note.getTitle();
        noteService.editNote(0, "         ", "         ");
        String newContent = note.getContent();
        String newTitle = note.getTitle();
        assertEquals(oldContent, newContent);
        assertEquals(oldTitle, newTitle);
    }

    @Test
    void editNoteNoSpaces() {
        NoteService noteService = new NoteService();
        Note note = new Note("Название3000", "Контентище5000");
        noteService.addNote(note);
        String oldContent = note.getContent();
        noteService.editNote(0, "     Новое    ", "         ");
        String newContent = note.getContent();
        String newTitle = note.getTitle();
        assertEquals(oldContent, newContent);
        assertEquals("Новое", newTitle);
    }

    @Test
    void editNoteNoSetCreatedAt() {
        NoteService noteService = new NoteService();
        Note note = new Note("Название3000", "Контентище5000");
        noteService.addNote(note);
        String oldCreatedAt = note.getCreatedAt().toString();
        noteService.editNote(0, "     Новое    ", "         ");
        String newCreatedAt = note.getCreatedAt().toString();
        assertEquals(oldCreatedAt, newCreatedAt);
    }

    @Test
    void editNoteNeighborhoods() {
        NoteService noteService = new NoteService();
        Note note0 = new Note("A", "B");
        noteService.addNote(note0);
        Note note1 = new Note("C", "D");
        noteService.addNote(note1);
        Note note2 = new Note("E", "F");
        noteService.addNote(note2);
        Note oldNote0 = noteService.getNote(0);
        Note oldNote2 = noteService.getNote(2);
        noteService.editNote(1, "     G    ", "  H       ");
        Note newNote0 = noteService.getNote(0);
        Note newNote2 = noteService.getNote(2);
        assertSame(oldNote0, newNote0);
        assertSame(oldNote2, newNote2);

    }


    @Nested
    class FindByTitleTests {
        private NoteService noteService;

        @BeforeEach
        void setUp() {
            noteService = new NoteService();
            noteService.addNote(new Note("Покупки", ""));
            noteService.addNote(new Note("Идеи", ""));
            noteService.addNote(new Note("ПОКУПКИ на неделю", ""));
            noteService.addNote(new Note("Книги", ""));
        }

        @Test
        void findByTitlePartial() {
            int[] result = noteService.findByTitleSingleLoop("пок");
            assertArrayEquals(new int[]{0, 2}, result);
        }

        @Test
        void findByTitleFull() {
            int[] result = noteService.findByTitleSingleLoop("книги");
            assertArrayEquals(new int[]{3}, result);
        }

        @Test
        void findByTitleNoMatch() {
            int[] result = noteService.findByTitleSingleLoop("xyz");
            assertArrayEquals(new int[]{}, result);
        }

        @Test
        void findByTitleEmptyService() {
            NoteService emptyService = new NoteService();
            int[] result = emptyService.findByTitleSingleLoop("xyz");
            assertArrayEquals(new int[]{}, result);
        }

        @Test
        void findByTitleAfterDelete() {
            int[] result = noteService.findByTitleSingleLoop("пок");
            assertArrayEquals(new int[]{0, 2}, result);
            noteService.deleteNote(0);
            int[] newResult = noteService.findByTitleSingleLoop("пок");
            assertArrayEquals(new int[]{1}, newResult);
        }
    }

    @Test
    void findByTitleEmptyNotes() {
        NoteService emptyService = new NoteService();
        assertEquals(0, emptyService.countEmptyNotes());
        assertNull(emptyService.findLongestNote());
    }

    @Test
    void countEmptyNotes() {
        NoteService noteService = new NoteService();
        noteService.addNote(new Note("A", ""));
        noteService.addNote(new Note("B", "  "));
        noteService.addNote(new Note("C", "abc"));
        assertEquals(2, noteService.countEmptyNotes());
    }

    @Test
    void findLongestNote() {
        NoteService noteService = new NoteService();
        noteService.addNote(new Note("A", "a"));
        noteService.addNote(new Note("B", "abcde"));
        noteService.addNote(new Note("C", "abc"));
        assertSame(noteService.findLongestNote(), noteService.getNote(1));
    }

    @Test
    void findFirstLongestNote() {
        NoteService noteService = new NoteService();
        noteService.addNote(new Note("A", "abc"));
        noteService.addNote(new Note("B", "xyz"));
        assertSame(noteService.findLongestNote(), noteService.getNote(0));
    }

    @Test
    void findFirstLongestNoteZeroIndex() {
        NoteService noteService = new NoteService();
        noteService.addNote(new Note("A", "abcdef"));
        noteService.addNote(new Note("B", "a"));
        assertSame(noteService.findLongestNote(), noteService.getNote(0));
    }

    @Test
    void findLongestNoteEmpty() {
        NoteService noteService = new NoteService();
        noteService.addNote(new Note("A", ""));
        assertSame(noteService.findLongestNote(), noteService.getNote(0));
    }
}
