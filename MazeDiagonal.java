package DSA;

public class MazeDiagonal {
    public static void main(String[] args) {
        tomovediagonal("",3,3);
    }
    public static void tomovediagonal(String path, int row, int col) {
        if(row==1 && col==1) {
            System.out.println(path);
            return;
        }

        if(row >1){
            tomovediagonal(path+"V",row-1,col);
        }
        if(col >1){
            tomovediagonal(path+"H",row,col-1);
        }
        if(row>1 && col >1){
            tomovediagonal(path+"D",row-1,col-1);
        }
    }
}
