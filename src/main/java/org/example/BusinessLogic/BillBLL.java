package org.example.BusinessLogic;

import org.example.DataAccess.BillDAO;
import org.example.Model.Bill;
import org.example.Model.BillItem;

public class BillBLL {
    private final BillDAO billDAO;

    public BillBLL() {
        this.billDAO = new BillDAO();
    }

    /**
     * Generates and saves a bill to the database
     *
     * @param bill the bill to generate
     * @throws IllegalArgumentException if the bill is invalid
     */
    public void generateBill1(Bill bill) throws IllegalArgumentException {
        validateBill(bill);

        if (!billDAO.saveBill(bill)) {
            throw new IllegalArgumentException("Failed to save bill to database");
        }
    }

    /**
     * Validates a bill before generation
     *
     * @param bill the bill to validate
     * @throws IllegalArgumentException if the bill is invalid
     */
    private void validateBill(Bill bill) throws IllegalArgumentException {
        if (bill == null) {
            throw new IllegalArgumentException("Bill cannot be null");
        }

        if (bill.orderId() <= 0) {
            throw new IllegalArgumentException("Invalid order ID");
        }

        if (bill.clientName() == null || bill.clientName().trim().isEmpty()) {
            throw new IllegalArgumentException("Client name is required");
        }

        if (bill.items() == null || bill.items().isEmpty()) {
            throw new IllegalArgumentException("Bill must contain at least one item");
        }

        if (bill.totalAmount() <= 0) {
            throw new IllegalArgumentException("Total amount must be positive");
        }

        for (BillItem item : bill.items()) {
            if (item.productId() <= 0) {
                throw new IllegalArgumentException("Invalid product ID in bill items");
            }
            if (item.productName() == null || item.productName().trim().isEmpty()) {
                throw new IllegalArgumentException("Product name is required in bill items");
            }
            if (item.price() <= 0) {
                throw new IllegalArgumentException("Price must be positive in bill items");
            }
            if (item.quantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be positive in bill items");
            }
            if (item.subtotal() <= 0) {
                throw new IllegalArgumentException("Subtotal must be positive in bill items");
            }
        }
    }
}
