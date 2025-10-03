package DSA;

import java.util.ArrayList;

public class SubSequence {
    public static void main(String[] args) {


       ArrayList<String> op = subseq2("abc","");
       System.out.println(op);
    }
    public static void subseq(String s, String ans) {
        if(s.isEmpty()){
            System.out.println(ans);
            return;
        }

        char ch = s.charAt(0);
        subseq(s.substring(1), ans+ch);
        subseq(s.substring(1), ans);

    }
    public static ArrayList<String> subseq2(String s, String ans) {
        if(s.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(ans);
            return list;
        }

        char ch = s.charAt(0);
        ArrayList<String> left = subseq2(s.substring(1), ans+ch);
        ArrayList<String> right = subseq2(s.substring(1), ans);
        left.addAll(right);
        return left;
    }
}
