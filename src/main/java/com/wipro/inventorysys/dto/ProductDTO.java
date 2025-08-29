package com.wipro.inventorysys.dto;

public class ProductDTO {
    private Long id;
    private String name;
    private int quantity;
    private double price;
    private Long categoryId;
    private Long supplierId;

    // Default constructor
    public ProductDTO() {}

    // Constructor with fields (optional)
    public ProductDTO(Long id, String name, int quantity, double price, Long categoryId, Long supplierId) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.categoryId = categoryId;
        this.supplierId = supplierId;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public Long getSupplierId() { return supplierId; }
    public void setSupplierId(Long supplierId) { this.supplierId = supplierId; }
}
