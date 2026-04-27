import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("please enter your number:");
        int num= input.nextInt();
        boolean isPalindrome = isPalindrome(num);
        if(isPalindrome) {
            System.out.println("Your number is palindrome:");
        }else{
            System.out.println("Your number is not palindrome:");
        }
    }
    public static boolean isPalindrome(int num){
        int original =num;
        int reverse =0;
        while (num > 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        return reverse == original;
    }

}
