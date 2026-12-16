import java.util.Arrays;

public class BubbleSort {
    static void main() {
        int[] a = {12, 3, 21, 6, 78, 9, 12, 34, 65, 99, 0, 5};

        for (int i=0; i<a.length-1; i++){
            for (int j=0; j<a.length-i-1;  j++){
                if (a[j] > a[j+1]){
                     int temp= a[j];
                    a[j]= a[j+1];
                    a[j+1]= temp;
                }
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
