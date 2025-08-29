package com.wipro.inventorysys.service;

import com.wipro.inventorysys.dto.CategoryDTO;
import com.wipro.inventorysys.entity.Category;
import com.wipro.inventorysys.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepo;

    public CategoryService(CategoryRepository categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    public List<CategoryDTO> getAllCategories() {
        return categoryRepo.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public CategoryDTO getCategoryById(Long id) {
        return categoryRepo.findById(id).map(this::convertToDTO).orElse(null);
    }

    public CategoryDTO createCategory(CategoryDTO dto) {
        Category category = new Category();
        category.setName(dto.getName());
        return convertToDTO(categoryRepo.save(category));
    }

    public void deleteCategory(Long id) {
        categoryRepo.deleteById(id);
    }

    private CategoryDTO convertToDTO(Category category) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        return dto;
    }
    
    public CategoryDTO updateCategory(Long id, CategoryDTO dto) {
        Category c = categoryRepo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Category not found: " + id));
        c.setName(dto.getName());
        return convertToDTO(categoryRepo.save(c));
    }
}
