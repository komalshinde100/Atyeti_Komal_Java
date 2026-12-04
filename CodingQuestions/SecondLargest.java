package CodingQuestions;

public class SecondLargest {
    static void main() {
        int []a ={12,22,33,45,67,98,7};
        int max =a[0];
        int secondMax=a[1];

        for (int i = 0; i <a.length ; i++) {
            if (max<a[i]){
                secondMax =max;
                max=a[i];
            } else if (secondMax<a[i] && a[i]!=max) {
                secondMax =a[i];
                
            }

        }
        System.out.println(max);
        System.out.println(secondMax);
    }
}
