package com.malak.dao;

import com.malak.models.Client;
import com.malak.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class ClientRepository extends RepositoryImpl<Client, Long> {

    public Optional<Client> findByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Client> query = session.createQuery(
                    "FROM Client WHERE courriel = :email", Client.class);
            query.setParameter("email", email);
            return Optional.ofNullable(query.uniqueResult());
        } catch (Exception e) {
            logger.error("Error finding client by email: {}", e.getMessage());
            return Optional.empty();
        }
    }

    public List<Client> findByName(String nom) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Client> query = session.createQuery(
                    "FROM Client WHERE LOWER(prenom) LIKE :pattern OR LOWER(nomFamille) LIKE :pattern",
                    Client.class);
            query.setParameter("pattern", "%" + nom.toLowerCase() + "%");
            return query.list();
        } catch (Exception e) {
            logger.error("Error finding clients by name: {}", e.getMessage());
            return List.of();
        }
    }

    public List<Client> findActiveClients() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Client WHERE actif = true", Client.class)
                    .list();
        } catch (Exception e) {
            logger.error("Error finding active clients: {}", e.getMessage());
            return List.of();
        }
    }
}