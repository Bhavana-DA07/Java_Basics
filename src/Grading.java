import jdk.jfr.Percentage;

import java.util.Scanner;

public class Grading {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Grading:");
        System.out.println("Please enter your percentage:");
        float percentage = input.nextFloat();

        if(percentage>=90) {
            System.out.println("Student grade is A");
        }else if (percentage>=75) {
            System.out.println("Student grade is B");
        }else if(percentage>=60) {
            System.out.println("Student grade is C,you must hard work next time");
        }else if(percentage>=30) {
            System.out.println("Student grade is D,and student must do hard work ");
        }else{
            System.out.println("Sorry , Otherwise student will failed in exams");

        }
    }
}
