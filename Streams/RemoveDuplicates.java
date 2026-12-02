package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    static void main() {
        List<Integer> list = Arrays.asList(1,2,3,4,3,21,1,2,5);
        List<Integer> rd = list.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println(rd);
    }
}
