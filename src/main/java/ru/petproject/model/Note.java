package ru.petproject.model;

import java.time.LocalDateTime;

public class Note {
    private String title;
    private String content;
    private final LocalDateTime createdAt;

    public Note(String title, String content){
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }

    public String getTitle() {
        return title;
    }
    public String getContent() {
        return content;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Note{title=" + title + ", content=" + content + ", createdAt=" + createdAt + "}";
    }
}
