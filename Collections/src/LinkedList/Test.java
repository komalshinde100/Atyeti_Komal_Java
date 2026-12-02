package LinkedList;

import java.util.LinkedList;

public class Test {
    static void main() {
        int target  =50;
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.addFirst(30);
        linkedList.addLast(50);
        linkedList.remove(0);
        boolean found = false;

        for (int i = 0; i < linkedList.size(); i++) {
            if(target==linkedList.get(i)){
                found = true;
                break;
            }
        }
        if(found){
            System.out.println("element found");
        }else{
            System.out.println("not found");
        }
//        System.out.println(max);
    }
}