public class LCM1 {
    public static void main(String[] args){
        int a = 15;
        int b= 20;
        int lcm = a*b;
        lcm = lcm/ lcm (a,b);
        System.out.println("lcm of"+ a +" ," + b + " = " + lcm);
    }
    public static int lcm(int a, int b){
        int gcd = 1;
        for(int i=1; i<=a && i<=b ;i++){
            if(a%i==0&& b%i==0){
                gcd=i;
            }
        }
        return gcd;

    }
}
