package CopyonWriteArrayList;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteDemo {
    static void main() {
        List<Integer> list = new CopyOnWriteArrayList<>();
        // "Copy on Write" means that whenever a write operation
        // like adding or removing an element
        // instead of directly modifying the existing list
        // a new copy of the list is created, and the modification is applied to that copy
        // This ensures that other threads reading the list while it’s being modified are unaffected.

        // Read Operations: Fast and direct, since they happen on a stable list without interference from modifications.
        // Write Operations: A new copy of the list is created for every modification.
        //                  The reference to the list is then updated so that subsequent reads use this new list.

        // notepad --> notepad-copy

        // read more

        List <String> shoppingList = new CopyOnWriteArrayList<>();
        shoppingList.add("milk");
        shoppingList.add("eggs");
        shoppingList.add("bread");
        System.out.println(shoppingList);

        for(String item: shoppingList){                         //enhanced for loop
            System.out.println(item);
            if(item.equals("eggs")){
                shoppingList.add("Butter");
                System.out.println("add butter while reading");
            }
        }
        System.out.println("updated shopping list:"+shoppingList);

        List<String> sharedList = new CopyOnWriteArrayList<>();
        sharedList.add("item1");
        sharedList.add("item2");
        sharedList.add("item3");
        Thread readerThread = new Thread(()-> {
            try {
                while(true){
                    for (String item: sharedList){
                        System.out.println(item);
                        Thread.sleep(100);
                    }
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        });

    }
}

