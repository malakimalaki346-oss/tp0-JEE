package com.malak.controllers;

import com.malak.dao.ClientRepository;
import com.malak.models.Client;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;

@WebServlet("/clients/form")
public class ClientFormServlet extends HttpServlet {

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
            Optional<Client> client = clientRepository.findById(id);
            client.ifPresent(c -> request.setAttribute("client", c));
        }

        request.getRequestDispatcher("/WEB-INF/views/clients/form.jsp")
                .forward(request, response);
    }
}