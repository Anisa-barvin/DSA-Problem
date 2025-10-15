package DSA;

import java.util.ArrayList;

public class DiceProblem {
    public static void main(String[] args) {
       ArrayList<String> ans = diceRet("",4);
       System.out.println(ans);
    }
    public static void dice(String input, int num) {
        if (num == 0) {
            System.out.println(input);
            return;
        }
        for (int i = 1; i <=6 && i<=num; i++) {
            dice(input + i, num - i);
        }
    }
    public static ArrayList<String> diceRet(String input, int num) {
        ArrayList<String> dice = new ArrayList<>();
        if (num == 0) {
            ArrayList<String> list = new ArrayList<>();
            list.add(input);
            return list;
        }
        for (int i = 1; i <=6 && i<=num; i++) {
            dice.addAll(diceRet(input + i, num - i));
        }
        return dice;
    }


}
