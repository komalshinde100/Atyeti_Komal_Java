package CodingQuestions;

public class MaxElementArray {
    static void main() {
        int[] a = {12,34,56,76,33,1};
        int max = a[0];

        for(int i=0; i<a.length; i++){
            if(max< a[i]){
                max = a[i];
            }
        }
        System.out.println(max);
    }
}
