import java.util.Scanner;

public class BitwiseComplement {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to show case of not complement:");
        System.out.println("Please enter your number : ");
        int num = input.nextInt();

        int result = ~ num;
        System.out.println("Your result is:"+ result);

    }
}
