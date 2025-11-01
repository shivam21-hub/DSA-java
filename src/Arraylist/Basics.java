package Arraylist;
import java.util.ArrayList;
public class Basics {
    public static void main(String[] args) {
//        Integer in = Integer.valueOf(9);
//        System.out.println(in);
//        Character c = Character.valueOf('a');
//        System.out.println(c);
//        Float f = Float.valueOf(3.14f);
//        System.out.println(f);

        ArrayList<Integer> l1 = new ArrayList<>();

        // add new element

        l1.add(5);
        l1.add(3);
        l1.add(8);

        // get an element at index i

      //  System.out.println(l1.get(2)); // 8

        // print with for loop

//        for(int i=0;i<l1.size();i++){
//            System.out.println(l1.get(i)); // 5 3 8
//        }

        // printing the Array list directly

        System.out.println(l1); // [5,3,8]

        // adding element at some index i
        l1.add(1 , 9);
        System.out.println(l1); // [5 , 9 , 3 , 8]

        // modifying element at 1
        l1.set(1,100);
        System.out.println(l1); // [5 , 100 . 3 , 8]

        // removing an element at index i
        l1.remove(1);
        System.out.println(l1); // [5 3 8]

        // removing an element e
        l1.remove(Integer.valueOf(3));
        System.out.println(l1); // [5 , 8]

        // checking if element exits
        boolean ans = l1.contains(Integer.valueOf(8));
        System.out.println(ans);

        // if you don't specify class , you can put anything inside
        ArrayList l = new ArrayList();
        l.add("Shivam");
        l.add(21);
        l.add(true);
        System.out.println(l);
    }
}
