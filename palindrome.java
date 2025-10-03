package DSA;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int temp = 0;
        boolean Palindrome = isPalindrome(number);
        if(Palindrome){
            System.out.println("Given Number is already a palindrome");
            System.out.println(number+" is a palindrome");
            return;
        }
        else{
            while (temp < 1){
               int newNumber = reverse(number);
               int add = number+newNumber;
               boolean palin = isPalindrome(add);
               if(palin){
                   System.out.println(add+" is a palindrome");
                   temp++;
               }
               number = add;

            }
        }



    }
    public static boolean isPalindrome(int number) {
        int original = number;
        int ans = 0;
        while(number>0)
        {
            int remainder = number % 10;
            ans = ans * 10 + remainder;
            number = number / 10;

        }
        if(ans == original){
            return true;
        }
        return false;
    }

    public static int reverse(int number) {
        int original = number;
        int rev = 0;
        while(number>0){
            int remainder = number % 10;
            rev = rev * 10 + remainder;
            number = number / 10;
        }
        int add = original+rev;
        System.out.println(original + " + " + rev + " = " + add);
        return rev;
    }
}
