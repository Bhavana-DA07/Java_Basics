import java.util.Scanner;

public class FloatingMultiplication {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter first floating number:");
        double first = input.nextDouble();
        System.out.println("Please enter second floating number:");
        double second =input.nextDouble();
        double mul = first*second;
        System.out.println("\n result is: "+ mul);
    }
}
