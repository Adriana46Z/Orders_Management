package org.example.BusinessLogic;

import org.example.DataAccess.OrderDAO;
import org.example.DataAccess.ProductDAO;
import org.example.Model.Order;
import org.example.Model.OrderItem;
import org.example.Model.Product;

import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;

public class OrderBLL {
    private final OrderDAO orderDAO;
    private final ProductDAO productDAO;

    public OrderBLL() {
        this.orderDAO = new OrderDAO();
        this.productDAO = new ProductDAO();
    }

    /**
     * Validate an order before place it
     */
    public void validateOrder(Order order) throws IllegalArgumentException {
        if (order.getClient() == null) {
            throw new IllegalArgumentException("Selectați un client!");
        }
        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Adăugați cel puțin un produs!");
        }

        for (OrderItem item : order.getItems()) {
            Product product = productDAO.findById(item.getProduct().getId());
            if (product == null) {
                throw new IllegalArgumentException("Produsul nu există!");
            }
            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Cantitatea trebuie să fie pozitivă pentru produsul " + product.getName());
            }
            if (item.getQuantity() > product.getStock()) {
                throw new IllegalArgumentException(
                        "Stoc insuficient pentru " + product.getName() +
                                " (Disponibil: " + product.getStock() + ")"
                );
            }
        }
    }

    /**
     * Process table data and create a list of OrderItems
     */
    public List<OrderItem> processOrderItems(DefaultTableModel productsModel) throws IllegalArgumentException {
        List<OrderItem> items = new ArrayList<>();

        for (int i = 0; i < productsModel.getRowCount(); i++) {
            boolean selected = (boolean) productsModel.getValueAt(i, 0);
            if (selected) {
                int productId = (int) productsModel.getValueAt(i, 1);
                String productName = (String) productsModel.getValueAt(i, 2);
                double price = (double) productsModel.getValueAt(i, 3);
                int stock = (int) productsModel.getValueAt(i, 4);
                int quantity;

                try {
                    quantity = Integer.parseInt(productsModel.getValueAt(i, 5).toString());
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Cantitatea trebuie să fie un număr întreg!");
                }

                if (quantity <= 0) {
                    throw new IllegalArgumentException(
                            "Cantitatea trebuie să fie mai mare decât 0 pentru produsul " + productName
                    );
                }

                if (quantity > stock) {
                    throw new IllegalArgumentException(
                            "Stoc insuficient pentru produsul " + productName +
                                    ". Stoc disponibil: " + stock
                    );
                }

                Product product = productDAO.findById(productId);
                if (product == null) {
                    throw new IllegalArgumentException("Produsul " + productName + " nu a fost găsit!");
                }

                OrderItem item = new OrderItem();
                item.setProduct(product);
                item.setQuantity(quantity);
                item.setSubtotal(price * quantity);
                items.add(item);
            }
        }

        if (items.isEmpty()) {
            throw new IllegalArgumentException("Selectati cel putin un produs!");
        }

        return items;
    }

    /**
     * Calculate total of a list of OrderItems
     */
    public double calculateTotalAmount(List<OrderItem> items) {
        return items.stream()
                .mapToDouble(OrderItem::getSubtotal)
                .sum();
    }

    /**
     * Place a valid order
     */
    public void placeOrder(Order order) throws IllegalArgumentException {
        validateOrder(order);
        if (!orderDAO.createOrder(order)) {
            throw new IllegalArgumentException("Eroare la salvarea comenzii in baza de date!");
        }
    }
}