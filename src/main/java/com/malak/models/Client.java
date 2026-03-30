package com.malak.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "client_id")
    private Long id;

    @Column(name = "prenom", nullable = false, length = 60)
    private String prenom;

    @Column(name = "nom_famille", nullable = false, length = 60)
    private String nomFamille;

    @Column(unique = true, nullable = false, length = 120)
    private String courriel;

    @Column(nullable = false, length = 255)
    private String motDePasse;

    @Column(name = "telephone", length = 20)
    private String telephone;

    @Column(name = "date_inscription")
    private LocalDateTime dateInscription;

    @Column(name = "actif")
    private boolean actif = true;

    public Client() {
        this.dateInscription = LocalDateTime.now();
    }

    public Client(String prenom, String nomFamille, String courriel, String motDePasse) {
        this.prenom = prenom;
        this.nomFamille = nomFamille;
        this.courriel = courriel;
        this.motDePasse = motDePasse;
        this.dateInscription = LocalDateTime.now();
        this.actif = true;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getNomFamille() { return nomFamille; }
    public void setNomFamille(String nomFamille) { this.nomFamille = nomFamille; }

    public String getCourriel() { return courriel; }
    public void setCourriel(String courriel) { this.courriel = courriel; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public LocalDateTime getDateInscription() { return dateInscription; }
    public void setDateInscription(LocalDateTime dateInscription) { this.dateInscription = dateInscription; }

    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }

    public String getNomComplet() {
        return prenom + " " + nomFamille;
    }

    @Override
    public String toString() {
        return String.format("Client[id=%d, %s %s, %s]", id, prenom, nomFamille, courriel);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Client)) return false;
        Client client = (Client) o;
        return Objects.equals(id, client.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}