package com.malak.dao;

import com.malak.models.Article;
import com.malak.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ArticleRepository extends RepositoryImpl<Article, Long> {

    public Optional<Article> findByReference(String reference) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Article> query = session.createQuery(
                    "FROM Article WHERE reference = :ref", Article.class);
            query.setParameter("ref", reference);
            return Optional.ofNullable(query.uniqueResult());
        } catch (Exception e) {
            logger.error("Error finding article by reference: {}", e.getMessage());
            return Optional.empty();
        }
    }

    public List<Article> searchByKeyword(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Article> query = session.createQuery(
                    "FROM Article WHERE LOWER(designation) LIKE :keyword OR LOWER(description) LIKE :keyword",
                    Article.class);
            query.setParameter("keyword", "%" + keyword.toLowerCase() + "%");
            return query.list();
        } catch (Exception e) {
            logger.error("Error searching articles: {}", e.getMessage());
            return List.of();
        }
    }

    public List<Article> findByCategory(String categorie) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Article> query = session.createQuery(
                    "FROM Article WHERE categorie = :cat", Article.class);
            query.setParameter("cat", categorie);
            return query.list();
        } catch (Exception e) {
            logger.error("Error finding articles by category: {}", e.getMessage());
            return List.of();
        }
    }

    public List<Article> findLowStock(int threshold) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Article> query = session.createQuery(
                    "FROM Article WHERE quantiteStock <= :threshold", Article.class);
            query.setParameter("threshold", threshold);
            return query.list();
        } catch (Exception e) {
            logger.error("Error finding low stock articles: {}", e.getMessage());
            return List.of();
        }
    }

    public List<Article> findByPriceRange(BigDecimal min, BigDecimal max) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Article> query = session.createQuery(
                    "FROM Article WHERE prixUnitaire BETWEEN :min AND :max ORDER BY prixUnitaire",
                    Article.class);
            query.setParameter("min", min);
            query.setParameter("max", max);
            return query.list();
        } catch (Exception e) {
            logger.error("Error finding articles by price range: {}", e.getMessage());
            return List.of();
        }
    }
}