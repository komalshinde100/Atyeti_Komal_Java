package Streams;

import java.util.Arrays;
import java.util.List;


public class SumOfElements {
    static void main() {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);
        int sum = numbers.stream()
                .reduce(0, (num1,num2)-> num1+num2);

        System.out.println(sum);


    }
}
