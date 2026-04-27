import java.util.Scanner;

public class SimpleInterest {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to simple interest calculation:");
        System.out.println("please enter your principle amount in Rs:");
        int principle = input.nextInt();
        System.out.println("please enter your rate of interest: ");
        float rate = input.nextFloat();
        System.out.println("How many years you are borrowing your money: ");
        float years = input.nextFloat();
        float interest = (principle*rate*years)/100;
        System.out.println("your simple interest is:"+interest);
    }
}
