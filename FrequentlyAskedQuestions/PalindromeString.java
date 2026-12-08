package FrequentlyAskedQuestions;

public class PalindromeString {
    static void main() {
        String s1 = "radar";
        String reversed = "";

        for (int i = 0; i < s1.length(); i++) {
            reversed = s1.charAt(i)+ reversed;

        }
        if(s1.equals(reversed)){
            System.out.println("Palindrome");
        }else{
            System.out.println("not a palindrome");
        }
    }
    }

