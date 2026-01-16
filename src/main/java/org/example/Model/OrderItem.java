package org.example.Model;

public class OrderItem {
    private Product product;
    private int quantity;
    private double subtotal;
    private int id;

    public OrderItem() {}

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public void setId(int id) {
        this.id=id;
    }
}