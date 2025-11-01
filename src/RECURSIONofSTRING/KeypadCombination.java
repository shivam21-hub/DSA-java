package RECURSIONofSTRING;

import java.util.Scanner;

public class KeypadCombination {

    static void Combination(String dig, String[] kp, String res){

        if(dig.length() == 0){
            System.out.print(res+" ");
            return;
        }
        int currNum = dig.charAt(0) - '0';
        String currChoices = kp[currNum];

        for(int i =0 ; i< currChoices.length(); i++){
            Combination(dig.substring(1), kp , res + currChoices.charAt(i));
        }
        return;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String dig = sc.nextLine();
        String[] kp = {"", "","abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        //              0   1   2      3      4      5      6       7      8       9

        Combination(dig , kp , "" );
    }
}
