package RECURSIONofSTRING;

import java.util.Scanner;

public class PrintSUBSEQUENCES {
    static void printSSQ(String s , String currAns){ // s = "abc" , currAns = ""
        if(s.isEmpty()){
            System.out.println(currAns);
            return;
        }

        char curr = s.charAt(0); // a
        String remSting = s.substring(1); // bc

        // curr char --> chooses to be a part of currAns
        printSSQ(remSting , currAns + curr); // bc , a

        // curr char --> does not choose to be part of currAns
        printSSQ(remSting , currAns); // bc , ""
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        printSSQ(s,"");
    }
}
