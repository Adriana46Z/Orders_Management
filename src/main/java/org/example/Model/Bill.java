package org.example.Model;

import java.time.LocalDateTime;
import java.util.List;

public record Bill(
        int orderId,
        String clientName,
        String clientAddress,
        LocalDateTime billDate,
        List<BillItem> items,
        double totalAmount
) {
    public String toFormattedString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FACTURA\n\n");
        sb.append("Nr. Factura: ").append(orderId).append("\n");
        sb.append("Client: ").append(clientName).append("\n");
        sb.append("Adresă: ").append(clientAddress).append("\n");
        sb.append("Data: ").append(billDate).append("\n\n");
        sb.append("PRODUSE:\n");

        sb.append(String.format("%-5s %-30s %-10s %-10s %-10s\n",
                "Cod", "Denumire", "Pret", "Cant.", "Total"));

        for (BillItem item : items) {
            sb.append(String.format("%-5d %-30s %-10.2f %-10d %-10.2f\n",
                    item.productId(),
                    item.productName(),
                    item.price(),
                    item.quantity(),
                    item.subtotal()));
        }

        sb.append("\nTOTAL DE PLATA: ").append(String.format("%.2f", totalAmount)).append(" RON");
        return sb.toString();
    }
}