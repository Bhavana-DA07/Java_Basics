import java.util.Scanner;

public class BitwiseAnd {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to Bitwise operators");
        System.out.println("Please enter the first number:");
        int first= input.nextInt();
        System.out.println("Now,Please enter the second number:");
        int second = input.nextInt();
         int result = first & second;

         System.out.println("Result is: " + result);
    }
}
