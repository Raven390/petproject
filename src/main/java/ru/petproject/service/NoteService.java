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
}
