package org.example.repository;

import org.example.config.HibernateConfig;
import org.example.entity.Customer;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class CustomerDAOHibernate implements CustomerDAO {
    @Override
    public void save(Customer customer) {
        Transaction transaction = null;
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(customer);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    @Override
    public List<Customer> findAll() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("from Customer", Customer.class).list();
        }
    }

    @Override
    public Customer findByEmail(String email) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Query<Customer> query = session.createQuery("from Customer where email = :email", Customer.class);
            query.setParameter("email", email);
            return query.uniqueResultOptional().orElse(null);
        }
    }

    @Override
    public void deleteByName(String name) {
        Transaction transaction = null;
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            String hql = "delete from Customer where name = :name";
            session.createMutationQuery(hql).setParameter("name", name).executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    @Override
    public boolean existsByName(String name) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            String hql = "select 1 from Customer where name = :name";
            Optional<Integer> result = session.createQuery(hql, Integer.class)
                                              .setParameter("name", name)
                                              .setMaxResults(1)
                                              .uniqueResultOptional();
            return result.isPresent();
        }
    }
}
