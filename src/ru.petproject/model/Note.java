package ru.petproject.model;

import java.time.LocalDateTime;


/**
* Модель заметки.
*/
public class Note {
    private String title;
    private String content;
    private LocalDateTime createdAt;

    public Note(String title, String content, LocalDateTime createdAt) {
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Заголовок: %s\nСодержание: %s\nДата создания: %s".formatted(title, content, createdAt);
    }
}
