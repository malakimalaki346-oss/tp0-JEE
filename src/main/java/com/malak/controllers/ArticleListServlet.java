package com.malak.controllers;

import com.malak.dao.ArticleRepository;
import com.malak.models.Article;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/articles")
public class ArticleListServlet extends HttpServlet {

    private ArticleRepository articleRepository;

    @Override
    public void init() {
        articleRepository = new ArticleRepository();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");
        String categorie = request.getParameter("categorie");

        List<Article> articles;

        if (keyword != null && !keyword.trim().isEmpty()) {
            articles = articleRepository.searchByKeyword(keyword);
            request.setAttribute("keyword", keyword);
        } else if (categorie != null && !categorie.isEmpty()) {
            articles = articleRepository.findByCategory(categorie);
            request.setAttribute("selectedCategory", categorie);
        } else {
            articles = articleRepository.findAll();
        }

        long totalArticles = articleRepository.count();
        List<Article> lowStock = articleRepository.findLowStock(10);

        request.setAttribute("articles", articles);
        request.setAttribute("totalArticles", totalArticles);
        request.setAttribute("lowStockCount", lowStock.size());

        request.getRequestDispatcher("/WEB-INF/views/articles/list.jsp")
                .forward(request, response);
    }
}