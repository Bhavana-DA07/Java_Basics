import java.util.Scanner;
public class Prime{
    public static boolean isPrime(int num){
        for(int i = 2;i<num;i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }

    public static void main (String [] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Please Enter your Number:");
        int num = input.nextInt();
        boolean isPrime = isPrime(num);
        if (isPrime){
            System.out.println("Entered Number is a Prime Number");
        }
        else{
            System.out.println("Entered Number is not a Prime Number");

        }
    }
}
