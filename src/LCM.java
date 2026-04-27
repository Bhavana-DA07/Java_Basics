public class LCM {
    public static void main(String[] args) {
        int a = 4;
        int b = 8;
        int lcm = a * b;
        int LCM = lcm / LCM(a,b);

        System.out.println("Lcm of " + a + "," + b + " = " + LCM);

    }
    public static int LCM(int a ,int b){
        int gcd = 1;
        int i=1;
        while(i<=a&& i<=b){
            if (a % i == 0 && b % i == 0) {
                gcd = i;
            }
                i++;

            }


        return gcd;

    }}



