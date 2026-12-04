package Streams;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterEvenNums {
    static void main() {
        List<Integer> numbers = Arrays.asList(1,2,4,3,4,5,6,7,8,12,11);

        List<Integer> evenNumbers = numbers.stream()
                .filter(n->n%2==0)
                .collect(Collectors.toList());

        System.out.println(evenNumbers);

    }
}
