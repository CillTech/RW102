package com.repository.impl;

import com.entity.Account;
import com.repository.IAccountRepository;
import com.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class AccountRepositoryImpl implements IAccountRepository {

    private final SessionFactory factory = HibernateUtils.getSessionFactory();

    @Override
    public List<Account> findAll() {
        try (Session session = factory.openSession()) {
            String hql = "FROM Account";
            Query<Account> query = session.createQuery(hql, Account.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Account> findByName(String name) {
        try (Session session = factory.openSession()) {
            String hql = "FROM Account WHERE username LIKE :search";
            Query<Account> query = session.createQuery(hql, Account.class);
            query.setParameter("search", "%" + name + "%");
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Account findById(int id) {
        try (Session session = factory.openSession()) {
            return session.find(Account.class, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void create(Account account) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            session.persist(account);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Account account, int id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Account existing = session.find(Account.class, id);
            if (existing != null) {
                existing.setEmail(account.getEmail());
                existing.setUsername(account.getUsername());
                existing.setFullName(account.getFullName());
                existing.setDepartment(account.getDepartment());
                existing.setPositionId(account.getPositionId());
                session.merge(existing);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Account existing = session.find(Account.class, id);
            if (existing != null) {
                session.remove(existing);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }
}