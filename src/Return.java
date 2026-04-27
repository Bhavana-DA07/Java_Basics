import java.util.Scanner;

public class Return {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        greet();
        int first = input.nextInt(); // here you should also give readNumber also
        int second = input.nextInt(); // same here also

        int sum = first + second;
        System.out.println("Sum of the number is :" + sum);
    }

    public static int readNumber() {
        Scanner input = new Scanner(System.in);
        System.out.println("please enter the number:");
        int number= input.nextInt();
        return number;
    }

    public static void greet() {
        System.out.println("Welcome to calculation");
    }
}
