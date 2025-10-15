package DSA;

import java.util.ArrayList;
import java.util.List;

public class SubSequence {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
       List<List<Integer>> ans = subseq3(arr);
       System.out.println(ans);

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

    public static List<List<Integer>>  subseq3(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>());
        for (int num : arr) {
            int n = res.size();
            for (int i = 0; i < n; i++) {
                List<Integer> list = new ArrayList<>(res.get(i));
                list.add(num);

                res.add(list);
                System.out.println(list);
                System.out.println(res);

            }
        }
        return res;

    }
}
