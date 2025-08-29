package com.wipro.inventorysys.dto;

public class CategoryDTO {
    private Long id;
    private String name;

    // Default constructor
    public CategoryDTO() {}

    // Constructor with fields (optional, helps in testing)
    public CategoryDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {   // <-- THIS was missing
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

	public static CategoryDTO updateCategory(Long id2, CategoryDTO dto) {
		// TODO Auto-generated method stub
		return null;
	}
}
