package org.example.BusinessLogic;

import org.example.DataAccess.ProductDAO;
import org.example.Model.Product;
import java.util.List;

public class ProductBLL {
    private final ProductDAO productDAO;

    public ProductBLL() {
        this.productDAO = new ProductDAO();
    }

    public void validateProduct(Product product) {
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Numele produsului este obligatoriu!");
        }
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Prețul trebuie să fie pozitiv!");
        }
        if (product.getStock() < 0) {
            throw new IllegalArgumentException("Stocul nu poate fi negativ!");
        }
    }

    public void insertProduct(Product product) {
        validateProduct(product);
        productDAO.insert(product);
    }

    public void updateProduct(Product product) {
        validateProduct(product);
        productDAO.update(product);
    }

    public Product findByIdProduct(int id) {
        return productDAO.findById(id);
    }

    public List<Product> findAllProducts() {
        return productDAO.findAll();
    }

    public boolean deleteProduct(int id) {
        return productDAO.delete(id);
    }
}