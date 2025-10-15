package DSA;

public class MazeAllPath {
    public static void main(String[] args) {
        boolean[][] board ={
                {true,true,true},
                {true,true,true},
                {true,true,true},
        };
        mazeAllPath("",board,0,0);
    }
    public static void mazeAllPath(String path, boolean[][] maze, int row, int col){
        if(row == maze.length-1 && col == maze[0].length-1){
            System.out.println(path);
            return;
        }
        if(!maze[row][col]){
            return;
        }
        maze[row][col] = false;
        if(row < maze.length-1){
            mazeAllPath(path+"D",maze,row+1,col);
        }
        if(col < maze[0].length-1){
            mazeAllPath(path+"R",maze,row,col+1);
        }
        if(row>0){
            mazeAllPath(path+"U",maze,row-1,col);
        }
        if(col>0){
            mazeAllPath(path+"L",maze,row,col-1);
        }
        maze[row][col] = true;
    }
}
