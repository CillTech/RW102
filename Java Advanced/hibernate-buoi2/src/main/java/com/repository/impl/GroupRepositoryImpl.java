package com.repository.impl;

import com.entity.Group;
import com.repository.IGroupRepository;
import com.utils.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class GroupRepositoryImpl implements IGroupRepository {

    private final SessionFactory factory = HibernateUtils.getSessionFactory();

    @Override
    public List<Group> findAll() {
        try (Session session = factory.openSession()) {
            String hql = "FROM Group";
            Query<Group> query = session.createQuery(hql, Group.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Group> findByName(String name) {
        try (Session session = factory.openSession()) {
            String hql = "FROM Group WHERE name LIKE :search";
            Query<Group> query = session.createQuery(hql, Group.class);
            query.setParameter("search", "%" + name + "%");
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Group findById(int id) {
        try (Session session = factory.openSession()) {
            return session.find(Group.class, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void create(Group group) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            session.persist(group);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Group group, int id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Group existing = session.find(Group.class, id);
            if (existing != null) {
                existing.setName(group.getName());
                existing.setCreator(group.getCreator());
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
            Group existing = session.find(Group.class, id);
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