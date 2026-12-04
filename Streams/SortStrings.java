package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortStrings {
    static void main() {
        List<String> list = Arrays.asList("Komal", "Shital", "Smruti", "Jack", "Eleven");
        List<String> sortStrings = list.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(sortStrings);
    }
}
