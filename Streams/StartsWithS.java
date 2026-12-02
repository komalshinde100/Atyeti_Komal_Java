package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StartsWithS {
    static void main() {
        List<String> list = Arrays.asList("bob", "tom", "smruti", "shital", "komal", "sam");

        Optional<String> firstName = list.stream()
                .filter(name -> name.startsWith("s"))
                .findFirst();

        System.out.println(firstName.orElse("not found"));
    }
}
