package INTERFACE;

import java.util.HashSet;

public class Setinterface {

    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(1);
        hs.add(2);
        hs.add(3);
        System.out.println(hs);
        hs.add(1);
        hs.add(1);
        hs.add(1);
        hs.add(2);
        hs.add(2);
        System.out.println(hs);
    }
}
