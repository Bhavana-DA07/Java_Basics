import java.util.Scanner;

public class ReverseDigit {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("please enter your number:");
        int num = input.nextInt();
        int reverse = reverse(num);
        System.out.println("reverse number is:"+reverse);
    }

public static int reverse(int num){
    int Newnum =0;
    while (num>0) {
        int digit = num % 10;
        Newnum = Newnum * 10 + digit;
        num = num / 10;
    }
    return Newnum;
    }

}
