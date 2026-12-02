package Streams.EmployeQuestions;

import java.util.Arrays;
import java.util.List;

public class Main {
    static void main() {

        List<Integer> list = Arrays.asList(10, 20, 5, 40, 15);

        int max = list.stream()
                .max(Integer::compareTo)
                .orElseThrow();

        int min = list.stream()
                .min(Integer::compareTo)
                .orElseThrow();

        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
    }

