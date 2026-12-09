package ru.petproject.utils;

import ru.petproject.model.Note;

public class ArrayUtils {
    public static Note[] grow(Note[] array) {
        int newNoteLength = (int) (array.length * 1.5);
        if (newNoteLength == array.length) {
            newNoteLength = array.length + 1;
        }
        Note[] newArray = new Note[newNoteLength];
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[i];
        }
        return newArray;
    }

    public static void removeAt(Note[] array, int size, int index) {
        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        array[size - 1] = null;
    }
}
