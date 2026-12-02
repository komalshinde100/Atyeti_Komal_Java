package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringsToUpperCase {
    static void main() {
        List<String> Capital = Arrays.asList("komal", "smruti", "shital");

        List<String> capitalWords = Capital.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(capitalWords);
    }
}
