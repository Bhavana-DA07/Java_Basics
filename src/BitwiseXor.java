import java.util.Scanner;

public class BitwiseXor {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Showcasing bitwise Xor operator :");
        System.out.println("Please enter first number:");
        int first = input.nextInt();
        System.out.println("Please enter second number :");
        int second = input.nextInt();
        int result = first^second;
         System.out.println("Result is:"+result);
    }
}
