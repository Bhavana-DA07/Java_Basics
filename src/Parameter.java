public class Parameter {
    public static int sumTwoNumbers(int first, int second) {
        System.out.println("First number is:" + first);
        System.out.println("Second number is:" + second);
        int sum = first + second;
        return sum;

    }

    public static void main(String[] args) {
        System.out.println(sumTwoNumbers(4,3));
        System.out.println(sumTwoNumbers(5,9));
        System.out.println(sumTwoNumbers(-66,76));
    }
}
