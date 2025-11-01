package BACKTRACKING;

public class RatinDeadmaze2Direction {
    // print total ways
    public static void mazePrint(int sr, int sc, int er, int ec, String s,int[][] maze){

        if(sc>ec || sr>er) return ;
        if(sc==ec && sr==er){
            System.out.println(s);
            return ;
        }
        if(maze[sr][sc]==0) return;
        // go down
        mazePrint(sr+1,sc,er,ec,s+"D",maze);
        // go right
        mazePrint(sr,sc+1,er,ec,s+"R",maze);
    }

    public static void main(String[] args) {
        int rows = 4;
        int cols = 6;
        int[][] maze = {{1,0,1,1,1,1},
                        {1,1,1,1,0,1},
                        {0,1,1,1,1,1},
                        {0,0,1,0,1,1}};
        mazePrint(0,0,rows-1,cols-1,"",maze);
        System.out.println();
    }
}
