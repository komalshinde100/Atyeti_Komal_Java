package FrequentlyAskedQuestions;

public class Swap2Strings {
    static void main() {
        String s1= "komal";
        String s2= "shinde";

        s1 = s1+s2;
        s2= s1.substring(0, s1.length()-s2.length());
        s1= s1.substring(s2.length());

        System.out.println(s1);
        System.out.println(s2);

    }
}
