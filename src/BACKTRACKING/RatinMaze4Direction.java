package BACKTRACKING;

import java.util.Scanner;

public class RatinMaze4Direction {
    // print total ways
    public static void mazePrint(int sr, int sc, int er, int ec, String s, boolean[][] isVisited){
        if (sr<0 || sc<0) return;
        if(sr>er || sc>ec) return;
        if(isVisited[sr][sc] == true) return;
        if(sr==er && sc==ec){
            System.out.println(s);
            return;
        }
        isVisited[sr][sc] = true;
        // go right
        mazePrint(sr,sc+1,er,ec,s+"R",isVisited);
        // go down
        mazePrint(sr+1,sc,er,ec,s+"D",isVisited);
        // go left
        mazePrint(sr,sc-1,er,ec,s+"L",isVisited);
        // go up
        mazePrint(sr-1,sc,er,ec,s+"U",isVisited);
        // BACKTRACKING
        isVisited[sr][sc] = false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        boolean[][] isVisited = new boolean[rows][cols];
        mazePrint(0,0,rows-1,cols-1,"",isVisited);
        System.out.println();
    }
}
