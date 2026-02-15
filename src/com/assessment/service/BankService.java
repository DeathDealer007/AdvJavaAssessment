package com.assessment.service;

public interface BankService {

    void createAccount(String accNo, String name, String mobile, double balance);

    double showBalance(String accNo);

    void deposit(String accNo, double amount);

    void withdraw(String accNo, double amount);

    void fundTransfer(String fromAcc, String toAcc, double amount);

    void printTransaction(String accNo);
}
