package BACKTRACKING;

public class RatinDeadMaze4Direction {
    public static void mazePrint(int sr, int sc, int er, int ec, String s, int[][] maze){
        if (sr<0 || sc<0) return;
        if(sr>er || sc>ec) return;
        if(sr==er && sc==ec){
            System.out.println(s);
            return;
        }
        if(maze[sr][sc] == 0) return; // blocked
        if(maze[sr][sc]==-1) return; // this was already visited
        maze[sr][sc] = -1; // check
        // go right
        mazePrint(sr,sc+1,er,ec,s+"R",maze);
        // go down
        mazePrint(sr+1,sc,er,ec,s+"D",maze);
        // go left
        mazePrint(sr,sc-1,er,ec,s+"L",maze);
        // go up
        mazePrint(sr-1,sc,er,ec,s+"U",maze);
        // BACKTRACKING
        maze[sr][sc] = 1;
    }
    public static void main(String[] args) {
        int rows = 4;
        int cols = 6;
        int[][] maze = {{1, 0, 1, 1, 1, 1},
                        {1, 1, 1, 1, 0, 1},
                        {0, 1, 1, 1, 1, 1},
                        {0, 0, 1, 0, 1, 1}};
        mazePrint(0, 0, rows - 1, cols - 1, "", maze);
        System.out.println();
    }
}
