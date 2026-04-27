import java.util.Scanner;

public class Relational {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to driving licence portal:");
        System.out.println("Please enter your age:");
        int age =input.nextInt();
        if(age>=18) {
            System.out.println("Eligible to drive");
        }else{
            System.out.println("Not eligible to drive");
        }
    }
}
