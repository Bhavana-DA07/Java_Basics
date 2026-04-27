import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Compound interest");
        System.out.println("please enter your principle amount Rs:");
        int principle=  input.nextInt();
        System.out.println("Now,please enter your rate of interest:");
        float rate = input.nextFloat();
        System.out.println("How many years are you borrowing your money:");
        float years = input.nextFloat();
        double CompInt = principle * Math.pow((1+rate/100),years);
        System.out.println("your compound interest is:"+CompInt);
    }
}
