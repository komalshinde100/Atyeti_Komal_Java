package Strings;

public class ReverseEachWord {
    static void main() {
        String str = "Java is a programming language";

        String[] words = str.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {

            String reverse = "";

            for (int j = words[i].length() - 1; j >= 0; j--) {
                reverse = reverse + words[i].charAt(j);
            }

            result = result + reverse + " ";
        }

        System.out.println(result);
    }
}
