package org.example.DataAccess;

import org.example.Connection.ConnectionFactory;
import org.example.Model.Client;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * DAO for Client
 * Extends AbstractDAO for using generic methods CRUD
 */
public class ClientDAO extends AbstractDAO<Client> {
    private static final Logger LOGGER = Logger.getLogger(ClientDAO.class.getName());

    public ClientDAO() {
        super(Client.class);
    }
}