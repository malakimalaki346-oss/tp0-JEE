package com.malak.controllers;

import com.malak.dao.ClientRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/clients/delete")
public class ClientDeleteServlet extends HttpServlet {

    private ClientRepository clientRepository;

    @Override
    public void init() {
        clientRepository = new ClientRepository();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            Long id = Long.parseLong(idParam);
            clientRepository.delete(id);
        }

        response.sendRedirect(request.getContextPath() + "/clients");
    }
}