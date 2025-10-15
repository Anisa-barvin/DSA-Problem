package DSA;

public class Backtracking {
    public static void main(String[] args) {
       int ans = mazeLR(3,3);
        System.out.println(ans);
    }
    public static int mazeLR(int row, int col) {

        if(row == 1 ||col==1){
            return 1;
        }

        int left = mazeLR(row-1,col);
        int right = mazeLR(row,col-1);
        return left+right;
    }

}
