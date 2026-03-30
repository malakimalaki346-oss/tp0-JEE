package com.malak.controllers;

import com.malak.dao.ArticleRepository;
import com.malak.models.Article;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/articles/save")
public class ArticleSaveServlet extends HttpServlet {

    private ArticleRepository articleRepository;

    @Override
    public void init() {
        articleRepository = new ArticleRepository();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        String designation = request.getParameter("designation");
        String description = request.getParameter("description");
        BigDecimal prixUnitaire = new BigDecimal(request.getParameter("prixUnitaire"));
        Integer quantiteStock = Integer.parseInt(request.getParameter("quantiteStock"));
        String reference = request.getParameter("reference");
        String categorie = request.getParameter("categorie");

        Article article;

        if (idParam != null && !idParam.isEmpty()) {
            // Update existing article
            Long id = Long.parseLong(idParam);
            article = articleRepository.findById(id).orElse(new Article());
            article.setDesignation(designation);
            article.setDescription(description);
            article.setPrixUnitaire(prixUnitaire);
            article.setQuantiteStock(quantiteStock);
            article.setReference(reference);
            article.setCategorie(categorie);
            articleRepository.update(article);
        } else {
            // Create new article
            article = new Article(designation, description, prixUnitaire,
                    quantiteStock, reference, categorie);
            articleRepository.save(article);
        }

        response.sendRedirect(request.getContextPath() + "/articles");
    }
}