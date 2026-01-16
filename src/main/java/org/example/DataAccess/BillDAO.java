package org.example.DataAccess;

import org.example.Connection.ConnectionFactory;
import org.example.Model.Bill;
import org.example.Model.BillItem;

import java.sql.*;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for Bill entities
 * Extends AbstractDAO to leverage generic database operations
 */
public class BillDAO extends AbstractDAO<Bill> {
    private static final Logger LOGGER = Logger.getLogger(BillDAO.class.getName());

    /**
     * Constructor - passes Bill class to the parent constructor
     */
    public BillDAO() {
        super(Bill.class);
    }

    /**
     * Saves a bill to the database using custom implementation
     * for handling the JSON items field
     *
     * @param bill the bill to save
     * @return true if save successful, false otherwise
     */
    public boolean saveBill(Bill bill) {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            String query = "INSERT INTO bills (order_id, client_name, client_address, issue_date, total_amount, items_json) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
            statement = connection.prepareStatement(query);

            statement.setInt(1, bill.orderId());
            statement.setString(2, bill.clientName());
            statement.setString(3, bill.clientAddress());
            statement.setTimestamp(4, Timestamp.valueOf(bill.billDate()));
            statement.setDouble(5, bill.totalAmount());
            statement.setString(6, convertItemsToJson(bill.items()));

            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error saving bill to database", e);
            return false;
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
    }

    /**
     * Override the insert method from AbstractDAO to handle the special
     * items_json field in bills table
     *
     * @param bill the bill to insert
     * @return the inserted bill with generated ID or null if operation fails
     */
    @Override
    public Bill insert(Bill bill) {
        boolean success = saveBill(bill);
        return success ? bill : null;
    }

    /**
     * Converts a list of BillItems to a JSON string representation
     *
     * @param items the bill items to convert
     * @return JSON string of bill items
     */
    private String convertItemsToJson(List<BillItem> items) {
        StringBuilder sb = new StringBuilder("[");
        for (BillItem item : items) {
            sb.append(String.format(
                    "{\"productId\":%d,\"productName\":\"%s\",\"price\":%.2f,\"quantity\":%d,\"subtotal\":%.2f},",
                    item.productId(), item.productName(), item.price(), item.quantity(), item.subtotal()
            ));
        }
        if (sb.length() > 1) sb.deleteCharAt(sb.length()-1);
        sb.append("]");
        return sb.toString();
    }

    /**
     * Override the createObject method to handle special fields like items_json
     *
     * @param resultSet the result set from the database query
     * @return the created Bill object
     * @throws SQLException if an error occurs during object creation
     */
    @Override
    protected Bill createObject(ResultSet resultSet) throws SQLException {
        Bill bill = super.createObject(resultSet);
        try {
            String itemsJson = resultSet.getString("items_json");
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Could not parse items_json field", e);
        }

        return bill;
    }
}