package org.example.Model;

public record BillItem(
        int productId,
        String productName,
        double price,
        int quantity,
        double subtotal
) {}
