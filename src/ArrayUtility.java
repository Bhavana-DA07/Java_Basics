public class ArrayUtility {
    public static void main(String[] args) {
        int[] arr = {50, 20, 90, 40};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum =sum+arr[i];

        }
        double average = (double) sum / arr.length;
        System.out.println("sum:" + sum);
        System.out.println("average:" + average);
    }
}

