package FrequentlyAskedQuestions;

public class SecondLargestArray {
    static void main() {
        int [] a = {10,20,30,1,32};
        int max = a[0];
        int secMax = a[1];

        for (int i =0; i<a.length; i++){
            if(max < a[i]){
                secMax = max;
                max = a[i];
            } else if (secMax<a[i]&& a[i]!=max) {
                secMax = a[i];

            }
        }
        System.out.println(max);
        System.out.println(secMax);
    }
}
