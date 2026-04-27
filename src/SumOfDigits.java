import java.util.Scanner;

public class SumOfDigits {
    public static int sumOfDigits(int num) {
        int sum = 0;
        while(num>0) {
            sum = sum + (num % 10);
            num = num / 10;
        }
        return sum;

    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("please enter your number: ");
        int num = input.nextInt();
        int sum = sumOfDigits(num);
        System.out.println("Sum is : " +sum);

    }
}
