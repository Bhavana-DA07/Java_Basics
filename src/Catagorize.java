import java.util.Scanner;

public class Catagorize {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to catagorise");
        System.out.println("Please enter your age: ");
        int age = input.nextInt();

        if(age<=13) {
            System.out.println("you are Child");
        }else if(age<=20) {
            System.out.println("you are in teen age");
        }else if(age<=60) {
            System.out.println("you are adult");
        }else if(age>=60) {
            System.out.println("you are senior citizen");
        }else{
            System.out.println("you are not a senior citizen");
        }

    }
}
