import java.util.Scanner;

public class MultiplicationTable {
    public static void multiplicationTable(int num) {
        int i = 1;
        while (i <= 10) {
            System.out.println(num + "x" + i   + "=" + (num * i));
            i++;
        }
    }public static void main (String[]args){
            Scanner input = new Scanner(System.in);
            System.out.println("welcome to multiplication table:");
            System.out.println("please enter your number:");
            int num = input.nextInt();
            multiplicationTable(num);

        }
    }

