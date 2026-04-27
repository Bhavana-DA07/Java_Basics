import java.util.Scanner;

public class Armstrong {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("please enter your number:");
        int num = input.nextInt();
        boolean isArmstrong = isArmstrong(num);
            if (isArmstrong) {
                System.out.println("your number is Armstrong: ");
            } else {
                System.out.println("your number is not Armstrong:");
            }

        }
    public static boolean isArmstrong(int num){
        int original = num;
        int sum = 0;
        while (num>0){
            int digit = num%10;
            sum = sum + digit*digit*digit;
            num =num/10;
        }
        return sum == original;
    }
}
