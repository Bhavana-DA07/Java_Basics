import java.util.Scanner;

public class LeftShift {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to ShowCase of leftShift:");
        System.out.println("Please enter number: ");
        int num = input.nextInt();

        int result = num << 1;
        System.out.println("Your result is:"+ result);

    }
}
