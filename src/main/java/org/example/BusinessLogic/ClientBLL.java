package org.example.BusinessLogic;

import org.example.DataAccess.ClientDAO;
import org.example.Model.Client;
import java.util.List;

public class ClientBLL {
    private final ClientDAO clientDAO;

    public ClientBLL() {
        this.clientDAO = new ClientDAO();
    }

    public void validateClient(Client client) {
        if (client.getName() == null || client.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Numele clientului este obligatoriu!");
        }
        if (client.getAge() < 18) {
            throw new IllegalArgumentException("Clientul trebuie să aibă minim 18 ani!");
        }
        if (client.getEmail() != null && !client.getEmail().contains("@")) {
            throw new IllegalArgumentException("Email invalid!");
        }
    }

    public void insertClient(Client client) {
        validateClient(client);
        clientDAO.insert(client);
    }

    public void updateClient(Client client) {
        validateClient(client);
        clientDAO.update(client);
    }

    public Client findByIdClient(int id) {
        return clientDAO.findById(id);
        //return null;
    }

    public List<Client> findAllClients() {
        return clientDAO.findAll();
    }

    public boolean deleteClient(int id) {
        return clientDAO.delete(id);
    }
}