package HASHSET;

import java.util.HashSet;

public class Basic {
    public static void main(String[] args) {
        HashSet<String> st = new HashSet<>();
        st.add("Shivam");
        st.add("Sangita");
        st.add("Shivu");
        System.out.println(st);
        st.remove("Shivu");
        System.out.println(st);
    }
}
