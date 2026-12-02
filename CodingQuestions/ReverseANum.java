package CodingQuestions;

public class ReverseANum {
    static void main() {
        int num = 1234;
        int rev =0;

        while(num>0){
            int digit = num%10;
            rev = rev*10 + digit;
            num = num/10;
        }
        System.out.println(rev);
    }
}
