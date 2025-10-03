//leet code - 744
package DSA;

import java.util.Scanner;

public class nextGreatestLetter {
    public static void main(String[] args) {
        char[] arr = {'c','f' ,'j'};
        char target = 'a';
        char ans = nextGreatestLetters(arr,target);
        System.out.println(ans);
    }
    public static char nextGreatestLetters(char[] letters, char target) {
        int s = 0;
        int e = letters.length;
        while (s < e) {
            int m = (s + e) / 2;
            if (target > letters[m]) {
                s = m + 1;
            }
            else if (target < letters[m]) {
                e = m - 1;
            }
        }
        return letters[s%letters.length];
    }
}
