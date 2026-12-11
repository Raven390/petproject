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

    public int[] findByTitle(String query) {
        int count = 0;
        try {
            for (int i = 0; i < size; i++) {
                Note note = notes[i];
                if (note.getTitle().toLowerCase().contains(query.toLowerCase())) {
                    count++;
                }
            }
        } catch (NullPointerException e) {
            return new int[0];
        }
        int[] found = new int[count];
        count = 0;
        for (int i = 0; i < size; i++) {
            Note note = notes[i];
            if (note.getTitle().toLowerCase().contains(query.toLowerCase())) {
                found[count] = i;
                count++;
            }
        }
        return found;
    }
}
