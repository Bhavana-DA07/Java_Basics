import java.util.Scanner;

public class Arithmetic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter first number:");
        int first = input.nextInt();
        System.out.println("Please enter second number:");
        int second = input.nextInt();
        int add = first + second;
        int sub = first - second;
        int multiply = first * second;
        System.out.println("Addition is:" + add);
        System.out.println("Substraction is:" + sub);
        System.out.println("Multiplication is:" + multiply);
    }
}
