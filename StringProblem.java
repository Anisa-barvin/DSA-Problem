package DSA;

import java.util.Scanner;

public class StringProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ans ="";
        ans = skip2("akjswdhapplefnfrjr");
        System.out.println(ans);
    }
    public static String skip(String s, String ans) {
        if(s.isEmpty()) return ans;
        char ch = s.charAt(0);
        if(ch =='a'){
           return skip(s.substring(1), ans);
        }

            ans = ans + ch;
          return skip(s.substring(1), ans);


    }

    public static String skip2(String s) {
        if(s.isEmpty()) return "";

        if(s.startsWith("app")){
            return skip2(s.substring(3));
        }

        return s.charAt(0)+skip2(s.substring(1));

    }


}
