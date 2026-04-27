import java.util.Scanner;

public class Factorial {
    public static int factorialNum(int num){
        int fact = 1;
        int i=1;
        while (i<=10){
            fact = fact*i;
            i++;
        }
        return fact;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("please enter your number:");
        int num = input.nextInt();
        int fact = factorialNum(num);
        System.out.println("factorial is:"+ fact);

    }
}
