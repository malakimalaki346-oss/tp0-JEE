package com.malak.controllers;

import com.malak.dao.ClientRepository;
import com.malak.models.Client;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/clients/save")
public class ClientSaveServlet extends HttpServlet {

    private ClientRepository clientRepository;

    @Override
    public void init() {
        clientRepository = new ClientRepository();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        String prenom = request.getParameter("prenom");
        String nomFamille = request.getParameter("nomFamille");
        String courriel = request.getParameter("courriel");
        String motDePasse = request.getParameter("motDePasse");
        String telephone = request.getParameter("telephone");

        Client client;

        if (idParam != null && !idParam.isEmpty()) {
            // Update existing client
            Long id = Long.parseLong(idParam);
            client = clientRepository.findById(id).orElse(new Client());
            client.setPrenom(prenom);
            client.setNomFamille(nomFamille);
            client.setCourriel(courriel);
            if (motDePasse != null && !motDePasse.isEmpty()) {
                client.setMotDePasse(motDePasse);
            }
            client.setTelephone(telephone);
            clientRepository.update(client);
        } else {
            // Create new client
            client = new Client(prenom, nomFamille, courriel, motDePasse);
            client.setTelephone(telephone);
            clientRepository.save(client);
        }

        response.sendRedirect(request.getContextPath() + "/clients");
    }
}