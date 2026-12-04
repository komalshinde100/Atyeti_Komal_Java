package CodingQuestions;

public class FactorialNum {
    static void main() {
        int num = 6;
        int fact = 1;

        for(int i=1; i<=num ; i++){
            fact = fact*i;

        }
        System.out.println(fact);
    }
}
