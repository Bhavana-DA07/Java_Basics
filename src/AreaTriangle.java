import java.util.Scanner;

public class AreaTriangle {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Area calculate");
        System.out.println("Please enter your base in cms:");
        double base =input.nextDouble();
        System.out.println("Please,now  enter your perpendicular height in cms:");
        double height = input.nextDouble();
        double area = (base*height)/2;
        System.out.println("The area of your triangle:"+area+ "cms2");

    }
}
