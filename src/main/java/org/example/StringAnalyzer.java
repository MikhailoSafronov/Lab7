package org.example;
import java.util.Arrays;

public class StringAnalyzer {

    private static double getAverageLength(String[] input) {
        return Arrays.stream(input)
                .mapToInt(String::length)
                .average()
                .orElse(0);
    }

    public static String[] getLongerThanAverage(String[] input) {
        double avg = getAverageLength(input);
        System.out.printf(">> Середня довжина рядків: %.2f%n", avg);

        return Arrays.stream(input)
                .filter(s -> s.length() > avg)
                .toArray(String[]::new);
    }

    public static String[] getShorterThanAverage(String[] input) {
        double avg = getAverageLength(input);
        System.out.printf(">> Середня довжина рядків: %.2f%n", avg);

        return Arrays.stream(input)
                .filter(s -> s.length() < avg)
                .toArray(String[]::new);
    }
}