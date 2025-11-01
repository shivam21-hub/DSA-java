package BACKTRACKING;

import java.util.Scanner;

public class RatinMaze2Direction {
    // print total ways
    public static void mazePrint(int sr, int sc, int er, int ec, String s){
        if(sc>ec || sr>er) return ;
        if(sc==ec && sr==er){
            System.out.println(s);
            return ;
        }
        // go down
        mazePrint(sr+1,sc,er,ec,s+"D");
        // go right
        mazePrint(sr,sc+1,er,ec,s+"R");
    }

    // total ways
    public static int maze(int sr, int sc, int er, int ec){
        if(sc>ec || sr>er) return 0;
        if(sc==ec && sr==er) return 1;
        int rightways = maze(sr,sc+1,er,ec);
        int downways = maze(sr+1,sc,er,ec);
        int totalways =  rightways + downways;
        return totalways;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int count = maze(1,1,rows,cols);
        System.out.println(count);
        System.out.println();
        mazePrint(1,1,rows,cols,"");
        System.out.println();
    }
}
