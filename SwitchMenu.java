package gr.aueb.cf.cf9.exercises;

import java.util.Scanner;

public class SwitchMenu {
    public static void main(String[] args) {
        int choise = 0;
        Scanner scanner = new Scanner(System.in);
        boolean runner = true;
        while(runner){
            choise = scanner.nextInt();
            switch (choise){
                case 1 -> {
                    System.out.println("Επιλέξατε εισαγωγή");

                }
                case 2 -> {
                    System.out.println("Επιλέξατε διαγραφή");
                    break;
                }
                case 3 -> {
                    System.out.println("Επιλέξατε ενημέρωση");
                    break;
                }
                case 4 -> {
                    System.out.println("Επιλέξατε αναζήτηση");
                    break;
                }
                case 5 -> {
                    System.out.println("Επιλέξατε έξοδο");
                    runner = false;
                    break;
                }
                default -> System.out.println("Please provide a number between 1 and 5");
            }
        }
    }
}
