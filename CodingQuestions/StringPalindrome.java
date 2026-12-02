package CodingQuestions;

public class StringPalindrome {
    static void main() {
        String s1 = "madam";
        StringBuilder sb = new StringBuilder(s1);
        sb.reverse();

        System.out.println(sb);
        if(s1.equals(sb.toString())){
            System.out.println("palidrome");
        }else{
            System.out.println("not a palindrome");
        }
    }
}
