import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("please enter the number:");
        int num = input.nextInt();
        int fibonacci = fibonacci(num);
        System.out.println("fibonacci sseries is:" + fibonacci);

    }

    public static int fibonacci(int num) {
        int a = 0, b = 1, c;
        int n = 10;
        System.out.println(a + " " + b);
        for (int i = 2; i < n; i++) {
            c = a + b;
            System.out.println("" + c);
            a = b;
            b = c;
        }
        return n;
    }
}
