import java.util.Scanner;

public class Adding {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcoming to adding:");
        System.out.println("please  enter value of A:");
        int a = input.nextInt();
        System.out.println("please enter value of B:");
        int b = input.nextInt();
        int Sum = a+b;
        System.out.println("addition of two number is:"+ Sum);

    }
}
