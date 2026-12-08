package FrequentlyAskedQuestions;

import java.util.Arrays;

public class Anagrams {
    static void main() {
        String s1= "care";
        String s2 = "race";

        char[] a = s1.toCharArray();
        char[] b= s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if(Arrays.equals(a,b)){
            System.out.println("yes they are anagrams");

        }else{
            System.out.println("no they arent");
        }

    }
}
