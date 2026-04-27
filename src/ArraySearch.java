import java.util.Scanner;

public class ArraySearch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = {1, 22, 43, 67, 76, 89, 97, 99, 45, 17, 5, 19};
        System.out.println("Enter the number you want to search:");
        int num = input.nextInt();
        boolean isFound = isFound(arr, num);
        if (isFound) {
            System.out.println(" Your number was found in the array ");
        } else {
            System.out.println(" Your  number was not found in the array");
        }

    }

    public static boolean isFound(int[] arr, int num) {
        int index = 0;
        while (index < arr.length) {
            if (arr[index] == num) {
                return true;
            }
            index++;
        }
            return false;

        }
    }

