package org.example;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] words = {
                "Java",
                "Programming",
                "Language",
                "Maths",
                "University",
                "Student",
                "API",
                "Spring"
        };

        System.out.println("Вхідний масив: " + Arrays.toString(words));


        Scanner scanner = new Scanner(System.in);

        System.out.println("Оберіть режим фільтрації:");
        System.out.println("1 -> Знайти рядки, які ДОВШІ за середнє");
        System.out.println("2 -> Знайти рядки, які КОРОТШІ за середнє");
        System.out.print("Ваш вибір (введіть 1 або 2): ");

        String choice = scanner.nextLine();
        String[] result;

        switch (choice) {
            case "1":
                System.out.println("Ви обрали: Більше середнього.");
                result = StringAnalyzer.getLongerThanAverage(words);
                break;
            case "2":
                System.out.println("Ви обрали: Менше середнього.");
                result = StringAnalyzer.getShorterThanAverage(words);
                break;
            default:
                System.out.println("Невірний вибір. Завершення програми.");
                scanner.close();
                return;
        }

        System.out.println("Результат: " + Arrays.toString(result));

        scanner.close();
    }
}