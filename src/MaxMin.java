public class MaxMin {
    public static void main(String[] args) {
        int[] arr = {10, 25, 7, 88, 66, 98};
        int min = arr[0];
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Minimum elements :" + min);
        System.out.println("Maximum elements:" + max);
    }
}