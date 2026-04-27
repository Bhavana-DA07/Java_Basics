import java.util.Scanner;
public class Reverse {
    public static int reverse(int num) {
        int Newnum = 0;
        while (num > 0) {
            int digit = num % 10;
            Newnum = Newnum * 10 + digit;
            num = num % 10;
        }
        return Newnum;

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("please enter the number:");
        int num = input.nextInt();
        int reverse = reverse(num);
        System.out.println("Reverse of your num is:" + reverse);

    }
}