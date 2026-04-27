import java.util.Scanner;

public class BitwiseOr {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to bitwise OR ");
        System.out.println("enter the first number: ");
        int first = input.nextInt();
        System.out.println("enter the second number: ");
        int second = input.nextInt();

        int result = first  |second;
        System.out.println("Result is :"+ result);
    }
}
