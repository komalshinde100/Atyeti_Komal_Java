package DSAProblems;

import java.util.Arrays;

public class OddElements {
    static void main() {
        int[] a = {3,2,4,1,7,5};
        int[] odd= new int[a.length];
        int j=0;

        for(int i=0; i<a.length; i++){
            if(a[i]%2!=0){
                odd[j]=a[i];
                j++;
            }
        }
        Arrays.sort(odd, 0, j);
        j=0;

        for (int i=0; i<a.length; i++){
            if (a[i]%2!=0){
                a[i]=odd[j];
                j++;
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
