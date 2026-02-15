package com.assessment.bean;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TRANSACTION_HISTORY")
public class TransactionBean {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "txn_seq_gen")
    @SequenceGenerator(
            name = "txn_seq_gen",
            sequenceName = "TXN_SEQ",
            allocationSize = 1
    )
    @Column(name = "transaction_id")
    private int transactionId;

    @Column(name = "type")
    private String type;   // DEPOSIT / WITHDRAW / TRANSFER

    @Column(name = "amount")
    private double amount;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "txn_date")
    private Date date;

    @ManyToOne
    @JoinColumn(name = "account_number")
    private BankBean account;

    // Default Constructor
    public TransactionBean() {
    }

    // Parameterized Constructor
    public TransactionBean(String type, double amount, Date date, BankBean account) {
        this.type = type;
        this.amount = amount;
        this.date = date;
        this.account = account;
    }

    // Getters and Setters

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public BankBean getAccount() {
        return account;
    }

    public void setAccount(BankBean account) {
        this.account = account;
    }

    @Override
    public String toString() {
        return "TransactionBean [transactionId=" + transactionId +
                ", type=" + type +
                ", amount=" + amount +
                ", date=" + date + "]";
    }
}
