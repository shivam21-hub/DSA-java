package HASHMAP;

import java.util.*;

public class BasicsMethods {
    public static void main(String[] args) {
        // Syantex
        HashMap<String ,Integer> hmp = new HashMap<>();
        hmp.put("Akash" , 21);
        hmp.put("Yash" , 16);
        hmp.put("Lav",17);
        hmp.put("Rishika" , 19);
        hmp.put("Harry" , 18);
        for (var key : hmp.keySet()){
            System.out.printf("Age of %s is %d\n" , key,hmp.get(key));
        }
        System.out.println();
        for (var i : hmp.entrySet()){
            System.out.printf("Age of %s is %d\n", i.getKey(),i.getValue());
        }

    }
}
