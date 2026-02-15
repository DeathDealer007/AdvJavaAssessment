package com.assessment.service;

import java.util.Date;
import java.util.List;

import com.assessment.bean.BankBean;
import com.assessment.bean.TransactionBean;
import com.assessment.bankDAO.BankDAO;

public class BankServiceImpl implements BankService {

    private BankDAO dao = new BankDAO();

    @Override
    public void createAccount(String accNo, String name, String mobile, double balance) {

        if (balance < 0)
            throw new RuntimeException("Initial balance cannot be negative.");

        BankBean existing = dao.findAccount(accNo);
        if (existing != null)
            throw new RuntimeException("Account already exists.");

        BankBean bean = new BankBean(accNo, name, mobile, balance);
        dao.createAccount(bean);
    }

    @Override
    public double showBalance(String accNo) {

        BankBean bean = dao.findAccount(accNo);
        if (bean == null)
            throw new RuntimeException("Account not found.");

        return bean.getBalance();
    }

    @Override
    public void deposit(String accNo, double amount) {

        if (amount <= 0)
            throw new RuntimeException("Deposit amount must be positive.");

        BankBean bean = dao.findAccount(accNo);
        if (bean == null)
            throw new RuntimeException("Account not found.");

        bean.setBalance(bean.getBalance() + amount);
        dao.updateAccount(bean);

        TransactionBean txn = new TransactionBean(
                "DEPOSIT",
                amount,
                new Date(),
                bean
        );

        dao.saveTransaction(txn);
    }

    @Override
    public void withdraw(String accNo, double amount) {

        if (amount <= 0)
            throw new RuntimeException("Withdraw amount must be positive.");

        BankBean bean = dao.findAccount(accNo);
        if (bean == null)
            throw new RuntimeException("Account not found.");

        if (bean.getBalance() < amount)
            throw new RuntimeException("Insufficient balance.");

        bean.setBalance(bean.getBalance() - amount);
        dao.updateAccount(bean);

        TransactionBean txn = new TransactionBean(
                "WITHDRAW",
                amount,
                new Date(),
                bean
        );

        dao.saveTransaction(txn);
    }

    @Override
    public void fundTransfer(String fromAcc, String toAcc, double amount) {

        if (amount <= 0)
            throw new RuntimeException("Transfer amount must be positive.");

        if (fromAcc.equals(toAcc))
            throw new RuntimeException("Cannot transfer to same account.");

        BankBean fromBean = dao.findAccount(fromAcc);
        BankBean toBean = dao.findAccount(toAcc);

        if (fromBean == null || toBean == null)
            throw new RuntimeException("One or both accounts not found.");

        if (fromBean.getBalance() < amount)
            throw new RuntimeException("Insufficient balance.");

        fromBean.setBalance(fromBean.getBalance() - amount);
        toBean.setBalance(toBean.getBalance() + amount);

        TransactionBean txn1 = new TransactionBean(
                "TRANSFER-DEBIT",
                amount,
                new Date(),
                fromBean
        );

        TransactionBean txn2 = new TransactionBean(
                "TRANSFER-CREDIT",
                amount,
                new Date(),
                toBean
        );

        dao.transferAmount(fromBean, toBean, txn1, txn2);
    }

    @Override
    public void printTransaction(String accNo) {

        List<TransactionBean> list = dao.getTransactions(accNo);

        if (list == null || list.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("---- Transaction History ----");

        for (TransactionBean txn : list) {
            System.out.println(
                    txn.getTransactionId() + " | " +
                    txn.getType() + " | " +
                    txn.getAmount() + " | " +
                    txn.getDate()
            );
        }
    }
}
