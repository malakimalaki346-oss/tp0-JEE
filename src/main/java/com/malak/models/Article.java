package com.malak.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "articles")
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "article_id")
    private Long id;

    @Column(nullable = false, length = 150)
    private String designation;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal prixUnitaire;

    @Column(name = "quantite_stock", nullable = false)
    private Integer quantiteStock;

    @Column(unique = true, nullable = false, length = 30)
    private String reference;

    @Column(name = "categorie", length = 50)
    private String categorie;

    @Column(name = "date_ajout")
    private LocalDateTime dateAjout;

    public Article() {
        this.dateAjout = LocalDateTime.now();
        this.quantiteStock = 0;
    }

    public Article(String designation, String description, BigDecimal prixUnitaire,
                   Integer quantiteStock, String reference, String categorie) {
        this.designation = designation;
        this.description = description;
        this.prixUnitaire = prixUnitaire;
        this.quantiteStock = quantiteStock;
        this.reference = reference;
        this.categorie = categorie;
        this.dateAjout = LocalDateTime.now();
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(BigDecimal prixUnitaire) { this.prixUnitaire = prixUnitaire; }

    public Integer getQuantiteStock() { return quantiteStock; }
    public void setQuantiteStock(Integer quantiteStock) { this.quantiteStock = quantiteStock; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public LocalDateTime getDateAjout() { return dateAjout; }
    public void setDateAjout(LocalDateTime dateAjout) { this.dateAjout = dateAjout; }

    public BigDecimal getValeurStock() {
        return prixUnitaire.multiply(BigDecimal.valueOf(quantiteStock));
    }

    @Override
    public String toString() {
        return String.format("Article[id=%d, %s, %s, stock=%d]", id, designation, reference, quantiteStock);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Article)) return false;
        Article article = (Article) o;
        return Objects.equals(id, article.id) || Objects.equals(reference, article.reference);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference);
    }
}