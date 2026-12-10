package ru.petproject.service;

import ru.petproject.model.Note;
import ru.petproject.utils.ArrayUtils;


public class NoteService {
    private Note[] notes = new Note[3];
    private int size = 0;

    public void addNote(Note note) {
        if (size == notes.length) {
            notes = ArrayUtils.grow(notes);
        }
        notes[size] = note;
        size++;
    }

    public int getSize() {
        return size;
    }

    int getCapacity() {
        return notes.length;
    }

    public Note[] getNotes() { //для теста на arrayutils
        return notes;
    }

    public boolean isValidIndex(int index) {
        return index >= 0 && index < size;
    }

    public Note getNote(int index) {
        return notes[index];
    }

    public Note deleteNote(int index) {
        Note deleted = notes[index];
        ArrayUtils.removeAt(notes, size, index);
        size--;
        return deleted;
    }

    public void editNote(int index, String newTitle, String newContent) {
        if (!newTitle.isBlank()) {
            notes[index].setTitle(newTitle.strip());
        }
        if (!newContent.isBlank()) {
            notes[index].setContent(newContent.strip());
        }
    }

}
