package Strings;

public class LongestWord {
    static void main() {
        String str = "Java is a powerful programming language";

        String[] words = str.split(" ");
        String longest = "";

        for (int i = 0; i < words.length; i++) {

            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }

        System.out.println("Longest word: " + longest);
    }
}
