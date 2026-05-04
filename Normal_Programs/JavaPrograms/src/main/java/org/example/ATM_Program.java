package org.example;

import java.util.Scanner;

public class ATM_Program {
    static double balance = 0;
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("***********************");
        System.out.println("BANKING PROGRAM");
        System.out.println("***********************");
        int choice;
        boolean isRunning = true;
        while(isRunning){
            System.out.println("1. Show Balance");
            System.out.println("2. Withdrawal");
            System.out.println("3. Deposit");
            System.out.println("4. Exit Application");
            System.out.print("Enter Your Choice (1-4): ");
            choice = scanner.nextInt();
            switch (choice){
                case 1-> showBalance(balance);
                case 2-> balance = balance - withdrawal();
                case 3-> balance = balance + deposit();
                case 4-> {
                    isRunning= false;
                    System.out.println("Exiting Application...");
                }
                default -> System.out.println("Invalid Choice Entered..");
            }
        }

    }
    private static double deposit() {
        System.out.print("Enter Amount To Deposit: ");
        double amount = scanner.nextDouble();
        if (amount <0){
            System.out.println("Amount Cannot be Negative..");
            return 0;
        } else {
            System.out.println("********************");
            System.out.println("Amount Deposited...");
            System.out.println("********************");
            return amount;
        }
    }

    private static double withdrawal() {
        System.out.print("Enter Amount To Withdrawal: ");
        double amount = scanner.nextDouble();
        if (amount<0){
            System.out.println("Amount Cannot Be Negative..");
            return 0;
        }
        else if (amount > balance) {
            System.out.println("Insufficient Balance For Withdrawal...");
            return 0;
        }
        else {
            System.out.println("********************");
            System.out.println("Amount Withdrawal...");
            System.out.println("********************");
            return  amount;
        }
    }

    private static void showBalance(double balance) {
        System.out.println("******************");
        System.out.printf("$%.2f\n", balance);
        System.out.println("******************");
    }
}
