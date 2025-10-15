package DSA;

import java.util.Arrays;

public class MazePrintPath {
    public static void main(String[] args) {
        boolean[][] board ={
                {true,true,true},
                {true,true,true},
                {true,true,true},
        };
        int[][] path = new int[board.length][board[0].length];
        mazePrintAllPath("",board,0,0,path,1);
    }
    public static void mazePrintAllPath(String p, boolean[][] maze, int row, int col,int[][] path,int step){
        if(row == maze.length-1 && col == maze[0].length-1){
            for(int[] arr : path){
                path[row][col] = step;
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(p);
            System.out.println();
            return;
        }
        if(!maze[row][col]){
            return;
        }
        maze[row][col] = false;
        path[row][col] = step;
        if(row < maze.length-1){
            mazePrintAllPath(p+"D",maze,row+1,col,path,step+1);
        }
        if(col < maze[0].length-1){
            mazePrintAllPath(p+"R",maze,row,col+1,path,step+1);
        }
        if(row>0){
            mazePrintAllPath(p+"U",maze,row-1,col,path,step+1);
        }
        if(col>0){
            mazePrintAllPath(p+"L",maze,row,col-1,path,step+1);
        }
        maze[row][col] = true;
        path[row][col] = 0;
    }
}
