package com.wipro.inventorysys.dto;

public class SupplierDTO {
    private Long id;
    private String name;
    private String contact;

    // Default constructor
    public SupplierDTO() {}

    // Constructor with fields (optional)
    public SupplierDTO(Long id, String name, String contact) {
        this.id = id;
        this.name = name;
        this.contact = contact;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
}
