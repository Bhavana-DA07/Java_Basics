import java.util.Scanner;

public class Logical {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to ticket discount calculation:");
        System.out.println("Please enter your age:");
        int age = input.nextInt();
        System.out.println("Are you female? (true/false)");
        boolean isFemale = input.nextBoolean();
         if(age<5) {
             System.out.println("Discount will be 75%");
         }else if(isFemale) {
             System.out.println("you got 50% discount");
         } else if (age >60 &&  !isFemale) {
             System.out.println("you got 25% discount");
         }else{
             System.out.println("you got no discount");
             
         }
    }
    }

