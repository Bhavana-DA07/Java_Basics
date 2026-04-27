import java.util.Scanner;

public class PositiveNegative {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter your number:");
        int num = input.nextInt();

        if(num>0) {
            System.out.println("Your number is Positive");
        }else if (num==0){
            System.out.println("your number is zero");
        }else{
            System.out.println("Your number is negative");

            }
        }


    }

