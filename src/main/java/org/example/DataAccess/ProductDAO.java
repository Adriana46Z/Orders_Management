package org.example.DataAccess;

import org.example.Connection.ConnectionFactory;
import org.example.Model.Product;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * DAO for Product
 * Extends AbstractDAO for using generic methods CRUD
 */
public class ProductDAO extends AbstractDAO<Product> {
    private static final Logger LOGGER = Logger.getLogger(ProductDAO.class.getName());

    public ProductDAO() {
        super(Product.class);
    }

    /**
     * Actualizează stocul unui produs
     * @param productId ID-ul produsului
     * @param quantityChange Cantitatea cu care se modifică stocul (negativ pentru scădere)
     * @return true dacă actualizarea s-a făcut cu succes, false altfel
     */
    public boolean updateStock(int productId, int quantityChange) {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            String query = "UPDATE product SET stock = stock + ? WHERE id = ?";
            statement = connection.prepareStatement(query);
            statement.setInt(1, quantityChange);
            statement.setInt(2, productId);

            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Error updating product stock: " + e.getMessage(), e);
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return false;
    }
}