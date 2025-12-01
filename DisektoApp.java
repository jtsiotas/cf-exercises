package gr.aueb.cf.cf9.exercises;

import java.util.Scanner;

public class DisektoApp {
    public static void main(String[] args) {
        int year = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please provide me a year...");
        year = scanner.nextInt();

        if ((year%4 == 0 && year%100 != 0) || (year%400==0)){
            System.out.println("Leap year");
        }
        else{
            System.out.println("Not a Leap Year");
        }
    }
}
