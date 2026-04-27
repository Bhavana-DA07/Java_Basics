import java.util.Scanner;

public class Number {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("please enter your number:");
        int num = input.nextInt();
        int i = 2;
        int sum =0;
        while (i<=num){

            sum = sum + i;
            i=i+2;
            System.out.println(" Sum of even number: " + sum);
        }

    }

}
