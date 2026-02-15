package com.assessment.controller;

import java.util.Scanner;

import com.assessment.service.BankService;
import com.assessment.service.BankServiceImpl;

public class BankController {

    public static void main(String[] args) {

        BankService service = new BankServiceImpl();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== ABC BANK WALLET SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Show Balance");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Fund Transfer");
            System.out.println("6. Print Transaction History");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Account Number: ");
                        String accNo = sc.next();

                        System.out.print("Enter Customer Name: ");
                        String name = sc.next();

                        System.out.print("Enter Mobile Number: ");
                        String mobile = sc.next();

                        System.out.print("Enter Initial Balance: ");
                        double balance = sc.nextDouble();

                        service.createAccount(accNo, name, mobile, balance);
                        System.out.println("Account created successfully!");
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.next();

                        double bal = service.showBalance(accNo);
                        System.out.println("Current Balance: " + bal);
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.next();

                        System.out.print("Enter Amount to Deposit: ");
                        double depositAmt = sc.nextDouble();

                        service.deposit(accNo, depositAmt);
                        System.out.println("Amount deposited successfully!");
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.next();

                        System.out.print("Enter Amount to Withdraw: ");
                        double withdrawAmt = sc.nextDouble();

                        service.withdraw(accNo, withdrawAmt);
                        System.out.println("Amount withdrawn successfully!");
                        break;

                    case 5:
                        System.out.print("Enter From Account Number: ");
                        String fromAcc = sc.next();

                        System.out.print("Enter To Account Number: ");
                        String toAcc = sc.next();

                        System.out.print("Enter Amount to Transfer: ");
                        double transferAmt = sc.nextDouble();

                        service.fundTransfer(fromAcc, toAcc, transferAmt);
                        System.out.println("Fund transferred successfully!");
                        break;

                    case 6:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.next();

                        service.printTransaction(accNo);
                        break;

                    case 7:
                        System.out.println("Thank you for using ABC Bank!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 7);

        sc.close();
    }
}
