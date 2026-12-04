package CodingQuestions;

import java.util.Arrays;

public class SortAnArray {
    static void main() {
        int[] a = {12,34,23,12,56,78,10,0,8,8,56};
        for (int i=0; i<a.length; i++);
            Arrays.sort(a);

        System.out.println(Arrays.toString(a));
    }
}
