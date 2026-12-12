
package org.suitt.pcci.it.ap.practice9;

import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static String inputString() {
        while (true) {
            System.out.println("Введіть рядок (мінімум 2 слова, кожне від 3 символів):");
            String text = scanner.nextLine().trim();

            String[] words = text.split("\\s+");

            boolean valid = words.length >= 2;

            for (String word : words) {
                if (word.length() < 3) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                return text;
            } else {
                System.out.println("Помилка! Спробуйте ще раз.");
            }
        }
    }

    public static String reverseString(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    public static String reverseWords(String text) {
        StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < text.length()) {
            if (Character.isWhitespace(text.charAt(i))) {
                result.append(text.charAt(i));
                i++;
            } else {
                int start = i;

                while (i < text.length()
                        && !Character.isWhitespace(text.charAt(i))) {
                    i++;
                }

                String word = text.substring(start, i);
                result.append(new StringBuilder(word).reverse());
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        System.out.println("Практична робота");

        String text = inputString();

        System.out.println("\nВведений рядок: " + text);

        System.out.println("\nОберіть функцію:");
        System.out.println("1 - Перевернути весь рядок");
        System.out.println("2 - Перевернути кожне слово окремо");

        int choice;

        while (true) {
            System.out.print("Ваш вибір: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1 || choice == 2) {
                    break;
                }
            } else {
                scanner.nextLine();
            }

            System.out.println("Неправильний вибір! Введіть 1 або 2.");
        }

        if (choice == 1) {
            System.out.println("Результат: " + reverseString(text));
        } else {
            System.out.println("Результат: " + reverseWords(text));
        }

        scanner.close();
    }
}
