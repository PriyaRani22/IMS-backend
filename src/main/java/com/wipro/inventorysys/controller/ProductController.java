package com.wipro.inventorysys.controller;


import com.wipro.inventorysys.dto.ProductDTO;
import com.wipro.inventorysys.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    public ProductController(ProductService productService) { this.productService = productService; }

    @PostMapping
    public ProductDTO create(@RequestBody ProductDTO dto) {
        return productService.createProduct(dto);
    }

    @PutMapping("/{id}")
    public ProductDTO update(@PathVariable Long id, @RequestBody ProductDTO dto) {
        return productService.updateProduct(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { productService.deleteProduct(id); }

    @GetMapping
    public Page<ProductDTO> list(Pageable pageable,
                                 @RequestParam(required = false) String q) {
        return productService.listProducts(pageable, q);
    }

    @GetMapping("/{id}")
    public ProductDTO getOne(@PathVariable Long id) {
        return productService.getProduct(id);
    }
}