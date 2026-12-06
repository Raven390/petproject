package ru.petproject.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class NoteTest {

    @Test
    void constructorSavesTitleAndContent() { //ну тут всё понятно
        // Arrange + Act
        Note note = new Note("Покупки", "Молоко");

        // Assert
        assertEquals("Покупки", note.getTitle());
        assertEquals("Молоко", note.getContent());
    }

    @Test
    void createdAtIsSetToCurrentTime() {
        LocalDateTime before = LocalDateTime.now();

        Note note = new Note("Покупки", "Молоко");

        LocalDateTime after = LocalDateTime.now();
        assertNotNull(note.getCreatedAt());
        assertFalse(note.getCreatedAt().isBefore(before));
        assertFalse(note.getCreatedAt().isAfter(after)); //проверяем что время ставится во время создания заметки
    }

    @Test
    void setTitleDoesNotChangeOtherFields() {
        Note note = new Note("Старое", "Текст");
        LocalDateTime createdAt = note.getCreatedAt();

        note.setTitle("Новое");

        assertEquals("Новое", note.getTitle());
        assertEquals("Текст", note.getContent());
        assertEquals(createdAt, note.getCreatedAt());
    }
}
