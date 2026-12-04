package CodingQuestions;

public class FibonacciSeries {
    static void main() {
        int a=0;
        int b=1;
        int c;

        for(int i=1; i<=4; i++){
            System.out.println(a);

            c=a+b;
            a=b;
            b=c;
        }
    }
}
