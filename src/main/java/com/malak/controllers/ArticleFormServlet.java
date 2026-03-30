package com.malak.controllers;

import com.malak.dao.ArticleRepository;
import com.malak.models.Article;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;

@WebServlet("/articles/form")
public class ArticleFormServlet extends HttpServlet {

    private ArticleRepository articleRepository;

    @Override
    public void init() {
        articleRepository = new ArticleRepository();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            Long id = Long.parseLong(idParam);
            Optional<Article> article = articleRepository.findById(id);
            article.ifPresent(a -> request.setAttribute("article", a));
        }

        request.getRequestDispatcher("/WEB-INF/views/articles/form.jsp")
                .forward(request, response);
    }
}