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

    public int[] findByTitleSingleLoop(String query) {
        if (query == null) {
            return new int[0];
        }
        int[] found = new int[size];
        int count = 0;
        for (int i = 0; i < size; i++) {
            Note note = notes[i];
            if (note.getTitle().toLowerCase().contains(query.toLowerCase())) {
                String noteTitle = note.getTitle().toLowerCase();
                if (noteTitle.contains(query.toLowerCase())) {
                    found[count] = i;
                    count++;
                }
            }
        }
        int[] foundWithoutNull = new int[count];
        System.arraycopy(found, 0, foundWithoutNull, 0, count);
        return foundWithoutNull;
    }

//    public int[] findByTitle(String query) {
//        if (query == null) {
//            return new int[0];
//        }
//        int count = 0;
//        for (int i = 0; i < size; i++) {
//            Note note = notes[i];
//            if (note.getTitle().toLowerCase().contains(query.toLowerCase())) {
//                String noteTitle = note.getTitle().toLowerCase();
//                if (noteTitle.contains(query.toLowerCase())) {
//                    count++;
//                }
//            }
//        }
//        int[] found = new int[count];
//        int indexOfTitle = 0;
//        for (int i = 0; i < size; i++) {
//            Note note = notes[i];
//            if (note.getTitle().toLowerCase().contains(query.toLowerCase())) {
//                String noteTitle = note.getTitle().toLowerCase();
//                if (noteTitle.contains(query.toLowerCase())) {
//                    found[indexOfTitle] = i;
//                    indexOfTitle++;
//                }
//            }
//        }
//        return found;
//    }
}
