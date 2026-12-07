package ru.petproject.utils;

import org.junit.jupiter.api.Test;
import ru.petproject.model.Note;

import static org.junit.jupiter.api.Assertions.*;

class ArrayUtilsTest {
    @Test
    void testArrayUtilsThree() {
        // Arrange + Act
        Note[] notes = new Note[3];
        for (int i = 0; i < 3; i++) {
            notes[i] = new Note("Покупки", "Молоко");
        }
        int notesLength = notes.length;
        int notesGrownLength = ArrayUtils.grow(notes).length;
        // Assert
        assertEquals(3, notesLength);
        assertEquals(4, notesGrownLength);

    }

    @Test
    void testArrayUtilsFour() {
        // Arrange + Act
        Note[] notes = new Note[4];
        for (int i = 0; i < 4; i++) {
            notes[i] = new Note("Покупки", "Молоко");
        }
        int notesLength = notes.length;
        int notesGrownLength = ArrayUtils.grow(notes).length;
        // Assert
        assertEquals(4, notesLength);
        assertEquals(6, notesGrownLength);

    }

    @Test
    void testArrayUtilsOne() {
        // Arrange + Act
        Note[] notes = new Note[1];
        for (int i = 0; i < 1; i++) {
            notes[i] = new Note("Покупки", "Молоко");
        }
        int notesLength = notes.length;
        int notesGrownLength = ArrayUtils.grow(notes).length;
        // Assert
        assertEquals(1, notesLength);
        assertEquals(2, notesGrownLength);

    }

    @Test
    void testArrayUtilsZero() {
        // Arrange + Act
        Note[] notes = new Note[0];
        for (int i = 0; i < 0; i++) {
            notes[i] = new Note("Покупки", "Молоко");
        }
        int notesLength = notes.length;
        int notesGrownLength = ArrayUtils.grow(notes).length;
        // Assert
        assertEquals(0, notesLength);
        assertEquals(1, notesGrownLength);

    }

    @Test
    void testArrayUtilsPlaces() {
        // Arrange + Act
        Note[] notes = new Note[3];
        notes[0] = new Note("Покупки", "Молоко");
        notes[1] = new Note("Купить цветы", "");
        notes[2] = new Note("Моя книга", "Это моя новая глава.");
        Note[] old = notes;
        Note[] grown = ArrayUtils.grow(old);
        // Assert
        for (int i = 0; i < old.length; i++) {
            assertSame(old[i], grown[i]);
        }

    }

    @Test
    void testArrayUtilsNull() {
        // Arrange + Act
        Note[] notes = new Note[3];
        notes[0] = new Note("Покупки", "Молоко");
        notes[1] = new Note("Купить цветы", "");
        notes[2] = new Note("Моя книга", "Это моя новая глава.");
        for (int i = 0; i < 5; i++) {
            notes = ArrayUtils.grow(notes);
        }
        // Assert
        for (int i = notes.length - 5; i < notes.length; i++) {
            assertNull(notes[i]);
        }

    }

}
