package Streams;

import java.util.ArrayList;
import java.util.List;

public class WithoutStreams {
    static void main() {
        List<Integer> salaryList= new ArrayList<>();
        salaryList.add(1000);
        salaryList.add(8755);
        salaryList.add(6544);
        salaryList.add(3000);
        salaryList.add(3003);

        int count = 0;
        for (Integer salary : salaryList){
            if(salary>3000){
                count++;
            }
        }
        System.out.println(count);
    }
}
