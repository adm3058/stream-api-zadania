package zad2.streamapi.zadania;

import java.util.Arrays;
import java.util.List;

public class Zadanie1 {

    public static void run() {
        List<Integer> numbers = Arrays.asList(
                15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2, 35, 28, 13, 6
        );

        List<Integer> result = numbers.stream()
                .filter(n -> n % 2 == 0)
                .sorted()
                .toList();

        System.out.println("Zadanie 1:");
        System.out.println(result);
        System.out.println();
    }
}
