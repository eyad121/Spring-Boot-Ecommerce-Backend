package com.ecommerce.controller;


import com.ecommerce.dto.ProductDTO;
import com.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

        @Autowired
        private ProductService productService;

        @GetMapping
        public ResponseEntity<Page<ProductDTO>> getAllProducts(
                @RequestParam(defaultValue = "0") int page,
                @RequestParam(defaultValue = "10") int size,
                @RequestParam(defaultValue = "id") String sortBy) {
            Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
            return ResponseEntity.ok(productService.getAllProducts(pageable));
        }

        @GetMapping("/search")
        public ResponseEntity<Page<ProductDTO>> searchProducts(
                @RequestParam String name,
                @RequestParam(defaultValue = "0") int page,
                @RequestParam(defaultValue = "10") int size) {
            Pageable pageable = PageRequest.of(page, size);
            return ResponseEntity.ok(productService.searchProducts(name, pageable));
        }

        @GetMapping("/{id}")
        public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
            return ResponseEntity.ok(productService.getProductById(id));
        }

        @GetMapping("/category/{categoryId}")
        public ResponseEntity<List<ProductDTO>> getProductsByCategory(@PathVariable Long categoryId) {
            return ResponseEntity.ok(productService.getProductsByCategory(categoryId));
        }

        @PostMapping
        public ResponseEntity<ProductDTO> createProduct(@Valid @RequestBody ProductDTO productDTO) {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(productService.createProduct(productDTO));
        }

        @PutMapping("/{id}")
        public ResponseEntity<ProductDTO> updateProduct(
                @PathVariable Long id,
                @Valid @RequestBody ProductDTO productDTO) {
            return ResponseEntity.ok(productService.updateProduct(id, productDTO));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
            productService.deleteProduct(id);
            return ResponseEntity.noContent().build();
        }
}
