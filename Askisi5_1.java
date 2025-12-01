package gr.aueb.cf.cf9.exercises;

import java.util.Scanner;

public class Askisi5_1 {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
    int n = 0;
    while (true) {
        int choise = chooseFromMenu();
        if (choise>=1 && choise<=5) {
            System.out.println("Δώστε αριθμό για αστεράκια");
            n = scanner.nextInt();
        }

        switch (choise) {
            case 1 -> printHorizontal(n);
            case 2 -> printVertical(n);
            case 3 -> printGrid(n);
            case 4 -> printTriangleGrid(n);
            case 5 -> printReverseTriangleGrid(n);
            case 6 -> System.out.println("Έξοδος");
            default -> System.out.println("Δώσε έγκυρη επιλογή...");
        }
        if (choise == 6) break;
    }

    }

    public static int chooseFromMenu(){
        int choice = 0;
        System.out.println("\n=== Menu ===");
        System.out.println("1. Εμφάνησε τα Αστεράκια οριζόντια");
        System.out.println("2. Εμφάνισε τα Αστεράκια κάθετα");
        System.out.println("3. Εμφάνισε n γραμμές με n αστεράκια");
        System.out.println("4. Εμφάνισε n γραμμές με αστεράκια 1 έως n");
        System.out.println("5. Εμφάνισε n γραμμές με αστεράκια n έως 1");
        System.out.println("6. Έξοδος από το πρόγραμμα");
        System.out.print("Δώσε επιλόγή");
        choice = scanner.nextInt();
        return choice;
    }

    public static void printHorizontal(int n){
        for (int i = 0; i<=n; i++){
            System.out.print("*");
        }
    }

    public static void printVertical(int n){
        for (int i = 0; i<=n; i++){
            System.out.println("*");
        }
    }

    public static void printGrid(int n){
        for (int i = 1; i<=n; i++){
            printHorizontal(n);
            System.out.println();
        }
    }

    public static void printTriangleGrid(int n){
        for (int i = 0; i<n; i++){
            printHorizontal(i);
            System.out.println();
        }
    }

    public static void printReverseTriangleGrid(int n){
        for (int i = 0; i<n; i++){
            int num = n - i -1;
            printHorizontal(num);
            System.out.println();
        }
    }


}
