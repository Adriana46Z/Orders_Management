package Presentation;

import org.example.BusinessLogic.BillBLL;
import org.example.BusinessLogic.ClientBLL;
import org.example.BusinessLogic.OrderBLL;
import org.example.BusinessLogic.ProductBLL;
import org.example.Model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main extends JFrame {
    private ClientBLL clientBLL;
    private ProductBLL productBLL;
    private OrderBLL orderBLL;
    private BillBLL billBLL;

    private JTabbedPane tabbedPane;
    private JTable clientTable;
    private JTable productTable;

    public Main() {
        super("Orders Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        applyCustomStyle();
        clientBLL = new ClientBLL();
        productBLL = new ProductBLL();
        orderBLL = new OrderBLL();
        billBLL = new BillBLL();

        initializeUI();
        refreshTables();
    }

    private void applyCustomStyle() {
        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        UIManager.put("Button.font", font);
        UIManager.put("Label.font", font);
        UIManager.put("TextField.font", font);
        UIManager.put("Table.font", font);
        UIManager.put("TableHeader.font", font.deriveFont(Font.BOLD, 14f));
        UIManager.put("Table.rowHeight", 28);
        UIManager.put("TabbedPane.font", font.deriveFont(Font.BOLD, 15f));
        UIManager.put("ComboBox.font", font);
        UIManager.put("TextArea.font", font);
    }

    private void initializeUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(205, 215, 255));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        topPanel.setBackground(new Color(200, 200, 255));

        JButton clientsButton = createStyledButton("Manage Clients");
        clientsButton.addActionListener(e -> tabbedPane.setSelectedIndex(0));

        JButton productsButton = createStyledButton("Manage Products");
        productsButton.addActionListener(e -> tabbedPane.setSelectedIndex(1));

        JButton newOrderButton = createStyledButton("Add New Order");
        newOrderButton.addActionListener(e -> showOrderDialog());

        topPanel.add(clientsButton);
        topPanel.add(productsButton);
        topPanel.add(newOrderButton);

        tabbedPane = new JTabbedPane();

        JPanel clientPanel = new JPanel(new BorderLayout());
        clientPanel.setBackground(Color.LIGHT_GRAY);
        clientTable = new JTable();
        styleTable(clientTable);
        JScrollPane clientScrollPane = new JScrollPane(clientTable);
        clientPanel.add(clientScrollPane, BorderLayout.CENTER);
        clientPanel.add(createClientButtonPanel(), BorderLayout.SOUTH);

        JPanel productPanel = new JPanel(new BorderLayout());
        productPanel.setBackground(Color.lightGray);
        productTable = new JTable();
        styleTable(productTable);
        JScrollPane productScrollPane = new JScrollPane(productTable);
        productPanel.add(productScrollPane, BorderLayout.CENTER);
        productPanel.add(createProductButtonPanel(), BorderLayout.SOUTH);

        tabbedPane.addTab("Clients", clientPanel);
        tabbedPane.addTab("Products", productPanel);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(new Color(50, 100, 200));
        button.setForeground(Color.BLACK);
        button.setPreferredSize(new Dimension(200, 45));
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setBorder(BorderFactory.createLineBorder(new Color(45, 45, 160)));
        return button;
    }

    private void styleTable(JTable table) {
        table.setFillsViewportHeight(true);
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setResizingAllowed(true);
        table.setShowGrid(true);
        table.setGridColor(Color.MAGENTA);
    }

    private JButton createFlatButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(new Color(45, 45, 160));
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setPreferredSize(new Dimension(200, 35));
        button.setBorder(BorderFactory.createLineBorder(new Color(200, 120, 15)));
        return button;
    }


    private JPanel createClientButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addButton = createFlatButton("Add Client");
        addButton.addActionListener(e -> showAddClientDialog());

        JButton editButton = createFlatButton("Edit Client");
        editButton.addActionListener(e -> showEditClientDialog());

        JButton deleteButton = createFlatButton("Delete Client");
        deleteButton.addActionListener(e -> deleteSelectedClient());

        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);

        return panel;
    }

    private JPanel createProductButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addButton = createFlatButton("Add Product");
        addButton.addActionListener(e -> showAddProductDialog());

        JButton editButton = createFlatButton("Edit Product");
        editButton.addActionListener(e -> showEditProductDialog());

        JButton deleteButton = createFlatButton("Delete Product");
        deleteButton.addActionListener(e -> deleteSelectedProduct());

        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);

        return panel;
    }

    private void refreshTables() {
        refreshClientTable();
        refreshProductTable();
    }

    private void refreshClientTable() {
        List<Client> clients = clientBLL.findAllClients();
        TableGenerator.updateTable(clientTable, clients);
    }

    private void refreshProductTable() {
        List<Product> products = productBLL.findAllProducts();
        TableGenerator.updateTable(productTable, products);
    }

    private void showAddClientDialog() {
        JDialog dialog = new JDialog(this, "Add Client", true);
        dialog.setSize(400, 300);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));

        JTextField nameField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField ageField = new JTextField();

        dialog.add(new JLabel("Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Address:"));
        dialog.add(addressField);
        dialog.add(new JLabel("Email:"));
        dialog.add(emailField);
        dialog.add(new JLabel("Age:"));
        dialog.add(ageField);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            try {
                Client client = new Client(
                        0,
                        nameField.getText(),
                        addressField.getText(),
                        emailField.getText(),
                        Integer.parseInt(ageField.getText())
                );
                clientBLL.insertClient(client);
                refreshClientTable();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Client added succesfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Varsta trebuie sa fie un numar!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.add(saveButton);
        dialog.add(cancelButton);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showEditClientDialog() {
        int selectedRow = clientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a client for edit it!", "Avertisment", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) clientTable.getValueAt(selectedRow, 0);
        Client client = clientBLL.findByIdClient(id);

        JDialog dialog = new JDialog(this, "Edit Client", true);
        dialog.setSize(400, 300);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));

        JTextField nameField = new JTextField(client.getName());
        JTextField addressField = new JTextField(client.getAddress());
        JTextField emailField = new JTextField(client.getEmail());
        JTextField ageField = new JTextField(String.valueOf(client.getAge()));

        dialog.add(new JLabel("Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Address:"));
        dialog.add(addressField);
        dialog.add(new JLabel("Email:"));
        dialog.add(emailField);
        dialog.add(new JLabel("Age:"));
        dialog.add(ageField);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            try {
                client.setName(nameField.getText());
                client.setAddress(addressField.getText());
                client.setEmail(emailField.getText());
                client.setAge(Integer.parseInt(ageField.getText()));

                clientBLL.updateClient(client);
                refreshClientTable();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Client updated succesfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Varsta trebuie sa fie un numar!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.add(saveButton);
        dialog.add(cancelButton);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void deleteSelectedClient() {
        int selectedRow = clientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a client for delete it!", "Avertisment", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) clientTable.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Do you really want to delete this client?",
                "Confirm deleting.",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean deleted = clientBLL.deleteClient(id);
            if (deleted) {
                refreshClientTable();
                JOptionPane.showMessageDialog(this, "Client deleted succesfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Stergerea a esuat!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    private void showAddProductDialog() {
        JDialog dialog = new JDialog(this, "Add a Product", true);
        dialog.setSize(400, 300);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));

        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField stockField = new JTextField();
        JTextField manufacturerField = new JTextField();

        dialog.add(new JLabel("Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Price:"));
        dialog.add(priceField);
        dialog.add(new JLabel("Stock:"));
        dialog.add(stockField);
        dialog.add(new JLabel("Retailer:"));
        dialog.add(manufacturerField);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            try {
                Product product = new Product(
                        0,
                        nameField.getText(),
                        Double.parseDouble(priceField.getText()),
                        Integer.parseInt(stockField.getText()),
                        manufacturerField.getText()
                );
                productBLL.insertProduct(product);
                refreshProductTable();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Product added succesfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Pretul si stocul trebuie sa fie numere!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.add(saveButton);
        dialog.add(cancelButton);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showEditProductDialog() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a product for edit it!", "Avertisment", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) productTable.getValueAt(selectedRow, 0);
        Product product = productBLL.findByIdProduct(id);

        JDialog dialog = new JDialog(this, "Edit Product", true);
        dialog.setSize(400, 300);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));

        JTextField nameField = new JTextField(product.getName());
        JTextField priceField = new JTextField(String.valueOf(product.getPrice()));
        JTextField stockField = new JTextField(String.valueOf(product.getStock()));
        JTextField manufacturerField = new JTextField(product.getManufacturer());

        dialog.add(new JLabel("Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Price:"));
        dialog.add(priceField);
        dialog.add(new JLabel("Stock:"));
        dialog.add(stockField);
        dialog.add(new JLabel("Retailer:"));
        dialog.add(manufacturerField);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            try {
                product.setName(nameField.getText());
                product.setPrice(Double.parseDouble(priceField.getText()));
                product.setStock(Integer.parseInt(stockField.getText()));
                product.setManufacturer(manufacturerField.getText());

                productBLL.updateProduct(product);
                refreshProductTable();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Product updated succesfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Pretul si stocul trebuie sa fie numere!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.add(saveButton);
        dialog.add(cancelButton);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void deleteSelectedProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a product for delete it!", "Avertisment", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) productTable.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Do you really want to delete this product?",
                "Confirm deleting.",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean deleted = productBLL.deleteProduct(id);
            if (deleted) {
                refreshProductTable();
                JOptionPane.showMessageDialog(this, "Product deleted succesfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Stergerea a esuat!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showOrderDialog() {
        JDialog dialog = new JDialog(this, "Add an order", true);
        dialog.setSize(800, 600);
        dialog.setLayout(new BorderLayout(10, 10));

        JPanel clientPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel clientLabel = new JLabel("Select client:");
        JComboBox<Client> clientCombo = new JComboBox<>();
        clientBLL.findAllClients().forEach(clientCombo::addItem);
        clientPanel.add(clientLabel);
        clientPanel.add(clientCombo);

        DefaultTableModel productsModel = new DefaultTableModel(
                new Object[]{"Selected", "ID", "Name", "Price", "Stock", "Quantity"}, 0) {
            @Override
            public Class<?> getColumnClass(int column) {
                return column == 0 ? Boolean.class : super.getColumnClass(column);
            }
        };

        JTable productsTable = new JTable(productsModel);
        productBLL.findAllProducts().forEach(p -> productsModel.addRow(
                new Object[]{false, p.getId(), p.getName(), p.getPrice(), p.getStock(), 1}));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton createOrderButton = new JButton("Place the order");
        createOrderButton.addActionListener(e -> processOrder(clientCombo, productsModel, dialog));

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(createOrderButton);
        buttonPanel.add(cancelButton);

        dialog.add(clientPanel, BorderLayout.NORTH);
        dialog.add(new JScrollPane(productsTable), BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void processOrder(JComboBox<Client> clientCombo, DefaultTableModel productsModel, JDialog dialog) {
        try {
            Client selectedClient = (Client) clientCombo.getSelectedItem();
            if (selectedClient == null) {
                throw new IllegalArgumentException("Select a client!");
            }

            List<OrderItem> items = orderBLL.processOrderItems(productsModel);
            double totalAmount = orderBLL.calculateTotalAmount(items);

            Order order = new Order();
            order.setClient(selectedClient);
            order.setOrderDate(new Date());
            order.setItems(items);
            order.setTotalAmount(totalAmount);

            orderBLL.placeOrder(order);

            generateAndShowBill(order);
            dialog.dispose();
            refreshTables();
            JOptionPane.showMessageDialog(this,
                    "Order placed succesfully!", "Succes", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(dialog,
                    ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generateAndShowBill(Order order) {
        List<BillItem> billItems = new ArrayList<>();
        for (OrderItem item : order.getItems()) {
            billItems.add(new BillItem(
                    item.getProduct().getId(),
                    item.getProduct().getName(),
                    item.getProduct().getPrice(),
                    item.getQuantity(),
                    item.getSubtotal()
            ));
        }

        Bill bill = new Bill(
                order.getId(),
                order.getClient().getName(),
                order.getClient().getAddress(),
                java.time.LocalDateTime.now(),
                billItems,
                order.getTotalAmount()
        );

        try {

            billBLL.generateBill1(bill);
            JDialog billDialog = new JDialog(this, "Bill #" + order.getId(), true);
            billDialog.setSize(600, 700);
            billDialog.setLayout(new BorderLayout());

            JTextArea billTextArea = new JTextArea(bill.toFormattedString());
            billTextArea.setEditable(false);
            billTextArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
            billTextArea.setMargin(new Insets(10, 10, 10, 10));

            JButton closeButton = new JButton("Close");
            closeButton.addActionListener(e -> billDialog.dispose());

            JPanel buttonPanel = new JPanel();
            buttonPanel.add(closeButton);

            billDialog.add(new JScrollPane(billTextArea), BorderLayout.CENTER);
            billDialog.add(buttonPanel, BorderLayout.SOUTH);

            billDialog.setLocationRelativeTo(this);
            billDialog.setVisible(true);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    "Eroare la generarea facturii: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            Main app = new Main();
            app.setVisible(true);
        });
    }
}