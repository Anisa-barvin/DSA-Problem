package DSA;

import java.util.ArrayList;

public class Permutation {
    public static void main(String[] args) {
        permutation("","abc");
ArrayList<String> ans = permutationRet("","abc");
System.out.println(ans);

    }
    static void permutation(String p, String up) {
        if(up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        for(int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i ,p.length());
            permutation(f+ch+s,up.substring(1));
        }
    }
    static ArrayList<String> permutationRet(String p, String up) {
        if(up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
           list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        char ch = up.charAt(0);
        for(int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i ,p.length());
          ArrayList<String> inside =  permutationRet(f+ch+s,up.substring(1));
          list.addAll(permutationRet(f+ch+s,up.substring(1)));
        }
        return list;
    }

}
