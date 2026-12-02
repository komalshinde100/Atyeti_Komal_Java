package CollectionPrograms;

import java.util.*;

class MostRepeatedElement {
    public static void main(String[] args) {

        int[] arr = {10, 20, 10, 30, 20, 10, 40};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            if (map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i]) + 1);
            } else {
                map.put(arr[i], 1);
            }
        }

        int maxCount = 0;
        int mostRepeated = 0;

        for (int key : map.keySet()) {

            if (map.get(key) > maxCount) {
                maxCount = map.get(key);
                mostRepeated = key;
            }
        }

        System.out.println("Most repeated element: " + mostRepeated);
        System.out.println("Frequency: " + maxCount);
    }
}
