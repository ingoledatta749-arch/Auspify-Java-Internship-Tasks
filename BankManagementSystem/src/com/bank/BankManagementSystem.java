package com.bank;

import java.util.ArrayList;
import java.util.Scanner;

public class BankManagementSystem {

    public static void main(String[] args) {

        ArrayList<Account> accounts = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== Bank Management System =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Display Account Details");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Invalid input! Enter a number.");
                sc.nextLine();
                choice = 0;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Account Number: ");
                    int accountNumber = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String accountHolder = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    if (balance < 0) {
                        System.out.println("Balance cannot be negative.");
                        break;
                    }

                    Account account = new Account(
                            accountNumber, accountHolder, balance);

                    accounts.add(account);

                    System.out.println("Account created successfully!");

                    break;

                case 2:

                    System.out.print("Enter Account Number: ");
                    int depositNumber = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();

                    boolean depositFound = false;

                    for (Account a : accounts) {

                        if (a.accountNumber == depositNumber) {

                            if (depositAmount > 0) {

                                a.balance += depositAmount;

                                a.transactionHistory.add(
                                        "Deposited: " + depositAmount);

                                System.out.println("Deposit successful!");

                            } else {
                                System.out.println("Invalid deposit amount.");
                            }

                            depositFound = true;
                            break;
                        }
                    }

                    if (!depositFound) {
                        System.out.println("Account not found!");
                    }

                    break;

                case 3:

                    System.out.print("Enter Account Number: ");
                    int withdrawNumber = sc.nextInt();

                    System.out.print("Enter Withdrawal Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    boolean withdrawFound = false;

                    for (Account a : accounts) {

                        if (a.accountNumber == withdrawNumber) {

                            if (withdrawAmount <= 0) {

                                System.out.println("Invalid withdrawal amount.");

                            } else if (withdrawAmount > a.balance) {

                                System.out.println("Insufficient balance!");

                            } else {

                                a.balance -= withdrawAmount;

                                a.transactionHistory.add(
                                        "Withdrawn: " + withdrawAmount);

                                System.out.println("Withdrawal successful!");
                            }

                            withdrawFound = true;
                            break;
                        }
                    }

                    if (!withdrawFound) {
                        System.out.println("Account not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Account Number: ");
                    int displayNumber = sc.nextInt();

                    boolean displayFound = false;

                    for (Account a : accounts) {

                        if (a.accountNumber == displayNumber) {

                            System.out.println("Account Number: " + a.accountNumber);
                            System.out.println("Account Holder: " + a.accountHolder);
                            System.out.println("Balance: " + a.balance);

                            displayFound = true;
                            break;
                        }
                    }

                    if (!displayFound) {
                        System.out.println("Account not found!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Account Number: ");
                    int historyNumber = sc.nextInt();

                    boolean historyFound = false;

                    for (Account a : accounts) {

                        if (a.accountNumber == historyNumber) {

                            System.out.println("\nTransaction History:");

                            for (String transaction : a.transactionHistory) {
                                System.out.println(transaction);
                            }

                            historyFound = true;
                            break;
                        }
                    }

                    if (!historyFound) {
                        System.out.println("Account not found!");
                    }

                    break;

                case 6:

                    System.out.println("Exiting Bank Management System.");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}