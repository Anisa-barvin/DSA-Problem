package DSA;

public class MazeRestriction {
    public static void main(String[] args) {
        boolean[][] board ={
                {true,true,true},
                {true,false,true},
                {true,true,true},
        };
        mazerestriction("",board,0,0);
    }
    public static void mazerestriction(String path,boolean[][] maze,int row,int col){
        if(row == maze.length-1 && col == maze.length-1){
            System.out.println(path);
            return;
        }
        if(maze[row][col]==false){
            return;
        }
        if(row< maze.length-1){
            mazerestriction(path+"D",maze,row+1,col);
        }
        if(col< maze[0].length-1){
            mazerestriction(path+"R",maze,row,col+1);
        }

    }
}
