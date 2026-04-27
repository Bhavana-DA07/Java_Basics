public class NumbOccurrence {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40, 20, 50, };
        int key = 20;
        int count = 0;

        int i = 0;
        while (i < arr.length) {
            if (arr[i] ==key) {
                count++;
            }
            i++;
        }
        System.out.println("number of occurrence :"+key +" ="+count);
}
}