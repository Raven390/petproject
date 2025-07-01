package ru.petproject;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.print("Введите слово: ");
        Scanner scanner = new Scanner(System.in);
        int hello = scanner.nextInt();
        for (int i = 0; i < 10; i += 2) {
            if (i == 6) {
                hello += 6;
            }
            System.out.println(hello);
        }

    }
}

