package com.malak.controllers;

import com.malak.dao.ClientRepository;
import com.malak.models.Client;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/clients")
public class ClientListServlet extends HttpServlet {

    private ClientRepository clientRepository;

    @Override
    public void init() {
        clientRepository = new ClientRepository();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Client> clients = clientRepository.findAll();
        long totalClients = clientRepository.count();

        request.setAttribute("clients", clients);
        request.setAttribute("totalClients", totalClients);
        request.getRequestDispatcher("/WEB-INF/views/clients/list.jsp")
                .forward(request, response);
    }
}