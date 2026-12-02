package com.repository.impl;

import com.entity.Account;
import com.entity.Group;
import com.entity.GroupAccount;
import com.entity.GroupAccountId;
import com.repository.IGroupAccountRepository;
import com.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class GroupAccountRepositoryImpl implements IGroupAccountRepository {

    private final SessionFactory factory = HibernateUtils.getSessionFactory();

    @Override
    public List<GroupAccount> findAll() {
        try (Session session = factory.openSession()) {
            String hql = "FROM GroupAccount";
            Query<GroupAccount> query = session.createQuery(hql, GroupAccount.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<GroupAccount> findByGroupId(int groupId) {
        try (Session session = factory.openSession()) {
            String hql = "FROM GroupAccount ga WHERE ga.id.groupId = :groupId";
            Query<GroupAccount> query = session.createQuery(hql, GroupAccount.class);
            query.setParameter("groupId", groupId);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public GroupAccount findById(int groupId, int accountId) {
        try (Session session = factory.openSession()) {
            return session.find(GroupAccount.class, new GroupAccountId(groupId, accountId));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void create(int groupId, int accountId) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Group group = session.getReference(Group.class, groupId);
            Account account = session.getReference(Account.class, accountId);

            GroupAccount groupAccount = GroupAccount.builder()
                    .id(new GroupAccountId(groupId, accountId))
                    .group(group)
                    .account(account)
                    .build();

            session.persist(groupAccount);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(GroupAccount groupAccount, int groupId, int accountId) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            GroupAccount existing = session.find(GroupAccount.class, new GroupAccountId(groupId, accountId));
            if (existing != null) {
                existing.setJoinDate(groupAccount.getJoinDate());
                session.merge(existing);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int groupId, int accountId) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            GroupAccount existing = session.find(GroupAccount.class, new GroupAccountId(groupId, accountId));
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