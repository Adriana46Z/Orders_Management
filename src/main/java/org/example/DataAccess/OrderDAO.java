package org.example.DataAccess;

import org.example.Connection.ConnectionFactory;
import org.example.Model.Order;
import org.example.Model.OrderItem;
import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * DAO for Order
 *
 */
public class OrderDAO {
    private static final Logger LOGGER = Logger.getLogger(OrderDAO.class.getName());

    private static final String INSERT_ORDER =
            "INSERT INTO orders (client_id, order_date, total_amount) VALUES (?, ?, ?)";
    private static final String INSERT_ORDER_ITEM =
            "INSERT INTO order_items (order_id, product_id, quantity, subtotal) VALUES (?, ?, ?, ?)";

    /**
     * Creează o comandă nouă cu articolele sale
     * @param order Comanda de salvat
     * @return true dacă salvarea s-a făcut cu succes, false altfel
     */
    public boolean createOrder(Order order) {
        Connection connection = null;
        PreparedStatement orderStmt = null;
        PreparedStatement itemStmt = null;
        ResultSet generatedKeys = null;

        try {
            connection = ConnectionFactory.getConnection();
            connection.setAutoCommit(false);

            LOGGER.info("inceput tranzactie pentru comanda");
            LOGGER.info("Client ID: " + order.getClient().getId());
            LOGGER.info("Numar produse: " + order.getItems().size());

            orderStmt = connection.prepareStatement(INSERT_ORDER, Statement.RETURN_GENERATED_KEYS);
            orderStmt.setInt(1, order.getClient().getId());
            orderStmt.setTimestamp(2, new Timestamp(order.getOrderDate().getTime()));
            orderStmt.setDouble(3, order.getTotalAmount());

            int affectedRows = orderStmt.executeUpdate();
            if (affectedRows == 0) {
                LOGGER.severe("Nu s-au afectat randuri la inserare order");
                throw new SQLException("Creating order failed, no rows affected.");
            }

            generatedKeys = orderStmt.getGeneratedKeys();
            if (!generatedKeys.next()) {
                LOGGER.severe("Nu s-a obținut ID pentru order");
                throw new SQLException("Creating order failed, no ID obtained.");
            }

            int orderId = generatedKeys.getInt(1);
            order.setId(orderId);
            LOGGER.info("Order creat cu ID: " + orderId);

            itemStmt = connection.prepareStatement(INSERT_ORDER_ITEM);
            ProductDAO productDAO = new ProductDAO();

            for (OrderItem item : order.getItems()) {
                LOGGER.info("Procesare produs ID: " + item.getProduct().getId() +
                        ", Cantitate: " + item.getQuantity());

                itemStmt.setInt(1, orderId);
                itemStmt.setInt(2, item.getProduct().getId());
                itemStmt.setInt(3, item.getQuantity());
                itemStmt.setDouble(4, item.getSubtotal());
                itemStmt.addBatch();

                if (!productDAO.updateStock(item.getProduct().getId(), -item.getQuantity())) {
                    throw new SQLException("Failed to update product stock");
                }
            }

            int[] itemsResult = itemStmt.executeBatch();
            LOGGER.info("Rezultat inserare items: " + Arrays.toString(itemsResult));

            connection.commit();
            LOGGER.info("Tranzactie finalizata cu succes");
            return true;

        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Eroare la salvarea comenzii: " + e.getMessage(), e);
            try {
                if (connection != null) {
                    connection.rollback();
                    LOGGER.info("Rollback efectuat");
                }
            } catch (SQLException ex) {
                LOGGER.log(Level.SEVERE, "Eroare la rollback: " + ex.getMessage(), ex);
            }
            return false;
        } finally {
            ConnectionFactory.close(generatedKeys);
            ConnectionFactory.close(orderStmt);
            ConnectionFactory.close(itemStmt);
            ConnectionFactory.close(connection);
        }
    }
}