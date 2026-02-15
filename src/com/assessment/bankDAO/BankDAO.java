package com.assessment.bankDAO;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.assessment.bean.BankBean;
import com.assessment.bean.TransactionBean;
import com.assessment.util.HibernateUtil;

public class BankDAO {

    // =========================
    // Create Account
    // =========================
    public void createAccount(BankBean bean) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction txn = null;

        try {
            txn = session.beginTransaction();
            session.save(bean);
            txn.commit();
        } catch (Exception e) {
            if (txn != null) txn.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    // =========================
    // Find Account
    // =========================
    public BankBean findAccount(String accountNumber) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        BankBean bean = null;

        try {
            bean = (BankBean) session.get(BankBean.class, accountNumber);
        } finally {
            session.close();
        }

        return bean;
    }

    // =========================
    // Update Account
    // =========================
    public void updateAccount(BankBean bean) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction txn = null;

        try {
            txn = session.beginTransaction();
            session.update(bean);
            txn.commit();
        } catch (Exception e) {
            if (txn != null) txn.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    // =========================
    // Save Transaction
    // =========================
    public void saveTransaction(TransactionBean txnBean) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction txn = null;

        try {
            txn = session.beginTransaction();
            session.save(txnBean);
            txn.commit();
        } catch (Exception e) {
            if (txn != null) txn.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    // =========================
    // Atomic Fund Transfer
    // =========================
    public void transferAmount(BankBean fromBean,
                               BankBean toBean,
                               TransactionBean txn1,
                               TransactionBean txn2) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction txn = null;

        try {
            txn = session.beginTransaction();

            session.update(fromBean);
            session.update(toBean);

            session.save(txn1);
            session.save(txn2);

            txn.commit();

        } catch (Exception e) {
            if (txn != null) txn.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    // =========================
    // Get Transaction History (HQL - Hibernate 4 Compatible)
    // =========================
    @SuppressWarnings("unchecked")
    public List<TransactionBean> getTransactions(String accNo) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        List<TransactionBean> list = null;

        try {
            list = session
                    .createQuery("from TransactionBean t " +
                                 "where t.account.accountNumber = :accNo " +
                                 "order by t.date desc")
                    .setParameter("accNo", accNo)
                    .list();
        } finally {
            session.close();
        }

        return list;
    }
}
