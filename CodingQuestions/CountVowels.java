package CodingQuestions;

public class CountVowels {
    static void main() {
        String s1 = "programming";
        int count = 0;

        for (int i = 0; i < s1.length(); i++) {

            char ch = s1.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u' ||
                    ch == 'A' || ch == 'E' || ch == 'I' ||
                    ch == 'O' || ch == 'U') {

                count++;
            }
        }

        System.out.println("Vowel count: " + count);
    }
    }

