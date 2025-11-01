package RECURSIONofSTRING;

import java.util.ArrayList;
import java.util.Scanner;

public class SUBSEQUENCESArraylist {

    static ArrayList<String> GetSSQ(String s){
        ArrayList<String> ans = new ArrayList<>();
        // BASE CASE
        if(s.isEmpty()){
            ans.add("");
            return ans;
        }
        char curr = s.charAt(0);
        ArrayList<String> SmallAns = GetSSQ(s.substring(1));

        for(String ss : SmallAns){
            ans.add(ss);
            ans.add(curr + ss);
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        ArrayList<String> ans = GetSSQ(s);
        for (String ss: ans){
            System.out.println(ss);
        }
    }
}
