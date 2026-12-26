package com.bank;

import java.util.ArrayList;

public class Account {

    int accountNumber;
    String accountHolder;
    double balance;

    ArrayList<String> transactionHistory = new ArrayList<>();

    public Account(int accountNumber, String accountHolder, double balance) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;

        transactionHistory.add("Account opened. Initial balance: " + balance);
    }
}