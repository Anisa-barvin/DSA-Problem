package DSA;

public class MazeToPrintPath {
    public static void main(String[] args) {
        toprintpath("",3,3);
    }
    public static void toprintpath(String path, int row, int col) {
        if(row == 1 && col == 1){
            System.out.println(path);
            return;
        }

        if(row >1){
            toprintpath(path+"D", row - 1, col);
        }
        if(col >1){
            toprintpath(path+"R", row , col -1);
        }
    }
}
