import java.util.Scanner;

public class reverseRightHalf {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("please enter the number of rows:");
        int rows = input.nextInt();
        reverseRightHalf(rows);

    }
    public static void reverseRightHalf(int maxRows){
        int rows = maxRows;
        while(rows >0){
            int i=0;
            while (i<rows){
                System.out.print(" *");
                i++;
            }
            System.out.println();
            rows--;
        }
    }
}
