package com.assessment.bean;


import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "ACCOUNT")
public class BankBean {

    @Id
    @Column(name = "account_number")
    private String accountNumber;

    @Column(name = "customer_name")
    private String customerName;

    @Column(name = "mobile_number")
    private String mobileNumber;

    @Column(name = "balance")
    private double balance;

    // One account can have many transactions
    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
    private List<TransactionBean> transactions;

    // Default Constructor
    public BankBean() {
    }

    // Parameterized Constructor
    public BankBean(String accountNumber, String customerName, String mobileNumber, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
        this.balance = balance;
    }

    // Getters and Setters

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public List<TransactionBean> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<TransactionBean> transactions) {
        this.transactions = transactions;
    }

    @Override
    public String toString() {
        return "BankBean [accountNumber=" + accountNumber +
                ", customerName=" + customerName +
                ", mobileNumber=" + mobileNumber +
                ", balance=" + balance + "]";
    }
}
