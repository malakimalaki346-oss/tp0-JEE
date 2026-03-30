package com.malak.dao;

import com.malak.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Optional;

public abstract class RepositoryImpl<T, K> implements Repository<T, K> {

    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected Class<T> entityType;

    @SuppressWarnings("unchecked")
    public RepositoryImpl() {
        this.entityType = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass())
                .getActualTypeArguments()[0];
    }

    @Override
    public T save(T entity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
            logger.info("Entity saved: {}", entity);
            return entity;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.error("Error saving entity: {}", e.getMessage());
            throw new RuntimeException("Erreur lors de l'enregistrement", e);
        }
    }

    @Override
    public T update(T entity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            T merged = session.merge(entity);
            tx.commit();
            logger.info("Entity updated: {}", merged);
            return merged;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.error("Error updating entity: {}", e.getMessage());
            throw new RuntimeException("Erreur lors de la mise à jour", e);
        }
    }

    @Override
    public Optional<T> findById(K id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            T entity = session.get(entityType, id);
            return Optional.ofNullable(entity);
        } catch (Exception e) {
            logger.error("Error finding entity by id {}: {}", id, e.getMessage());
            return Optional.empty();
        }
    }

    @Override
    public List<T> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM " + entityType.getSimpleName(), entityType)
                    .list();
        } catch (Exception e) {
            logger.error("Error finding all entities: {}", e.getMessage());
            return List.of();
        }
    }

    @Override
    public void delete(K id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            T entity = session.get(entityType, id);
            if (entity != null) {
                session.remove(entity);
                logger.info("Entity deleted with id: {}", id);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.error("Error deleting entity: {}", e.getMessage());
            throw new RuntimeException("Erreur lors de la suppression", e);
        }
    }

    @Override
    public void deleteEntity(T entity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.remove(entity);
            tx.commit();
            logger.info("Entity deleted: {}", entity);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.error("Error deleting entity: {}", e.getMessage());
            throw new RuntimeException("Erreur lors de la suppression", e);
        }
    }

    @Override
    public long count() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT COUNT(*) FROM " + entityType.getSimpleName(), Long.class)
                    .getSingleResult();
        } catch (Exception e) {
            logger.error("Error counting entities: {}", e.getMessage());
            return 0;
        }
    }

    @Override
    public boolean exists(K id) {
        return findById(id).isPresent();
    }
}