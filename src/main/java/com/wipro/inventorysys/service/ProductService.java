package com.wipro.inventorysys.service;

import com.wipro.inventorysys.dto.ProductDTO;
import com.wipro.inventorysys.entity.Product;
import com.wipro.inventorysys.repository.ProductRepository;
import com.wipro.inventorysys.repository.CategoryRepository;
import com.wipro.inventorysys.repository.SupplierRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;
    private final SupplierRepository supplierRepo;

    public ProductService(ProductRepository p, CategoryRepository c, SupplierRepository s) {
        this.productRepo = p; this.categoryRepo = c; this.supplierRepo = s;
    }


    public Page<ProductDTO> listProducts(Pageable pageable, String q) {
        Page<Product> page = (q == null || q.isBlank())
                ? productRepo.findAll(pageable)
                : productRepo.findByNameContainingIgnoreCase(q, pageable);
        return page.map(this::toDto);
    }

    public ProductDTO getProduct(Long id) {
        Product p = productRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
        return toDto(p);
    }

    private ProductDTO toDto(Product p) {
        Long catId = p.getCategory() != null ? p.getCategory().getId() : null;
        Long supId = p.getSupplier() != null ? p.getSupplier().getId() : null;
        return new ProductDTO(p.getId(), p.getName(), p.getQuantity(), p.getPrice(), catId, supId);
    }


    public ProductDTO createProduct(ProductDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setQuantity(dto.getQuantity());
        product.setPrice(dto.getPrice());
        
        // Set category if provided
        if (dto.getCategoryId() != null) {
            product.setCategory(categoryRepo.findById(dto.getCategoryId())
                    .orElse(null));
        }
        
        // Set supplier if provided
        if (dto.getSupplierId() != null) {
            product.setSupplier(supplierRepo.findById(dto.getSupplierId())
                    .orElse(null));
        }
        
        Product saved = productRepo.save(product);
        return toDto(saved);
    }

    public ProductDTO updateProduct(Long id, ProductDTO dto) {
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
        
        product.setName(dto.getName());
        product.setQuantity(dto.getQuantity());
        product.setPrice(dto.getPrice());
        
        // Update category if provided
        if (dto.getCategoryId() != null) {
            product.setCategory(categoryRepo.findById(dto.getCategoryId())
                    .orElse(null));
        } else {
            product.setCategory(null);
        }
        
        // Update supplier if provided
        if (dto.getSupplierId() != null) {
            product.setSupplier(supplierRepo.findById(dto.getSupplierId())
                    .orElse(null));
        } else {
            product.setSupplier(null);
        }
        
        Product saved = productRepo.save(product);
        return toDto(saved);
    }

    public void deleteProduct(Long id) {
        if (!productRepo.existsById(id)) {
            throw new IllegalArgumentException("Product not found: " + id);
        }
        productRepo.deleteById(id);
    }
}