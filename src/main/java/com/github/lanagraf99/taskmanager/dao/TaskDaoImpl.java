package com.github.lanagraf99.taskmanager.dao;

import com.github.lanagraf99.taskmanager.model.Task;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class TaskDaoImpl implements TaskDao {

    private final SessionFactory sessionFactory;

    public TaskDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public void save(Task task) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                session.persist(task);
                tx.commit();
            } catch (Exception e) {
                tx.rollback();
                throw e;
            }
        }
    }

    @Override
    public Task findById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.find(Task.class, id);
        }
    }

    @Override
    public List<Task> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Task", Task.class).list();
        }
    }

    @Override
    public List<Task> findByCategory(String category) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Task WHERE category = :category", Task.class)
                    .setParameter("category", category)
                    .list();
        }
    }

    @Override
    public void update(Task task) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                session.merge(task);
                tx.commit();
            } catch (Exception e) {
                tx.rollback();
                throw e;
            }
        }
    }

    @Override
    public void delete(Long id) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                Task task = session.find(Task.class, id);
                if (task != null) {
                    session.remove(task);
                }
                tx.commit();
            } catch (Exception e) {
                tx.rollback();
                throw e;
            }
        }
    }
}