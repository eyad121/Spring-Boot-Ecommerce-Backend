package com.ecommerce.controller;


import com.ecommerce.dto.CategoryDTO;
import com.ecommerce.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
private final CategoryService categoryService;

public CategoryController(CategoryService categoryService) {  // Constructor injection
    this.categoryService = categoryService;
}

// GET ALL CATEGORIES
@GetMapping
public ResponseEntity<List<CategoryDTO>> getAllCategories() {
    return ResponseEntity.ok(categoryService.getAllCategories());
}

// GET CATEGORY BY ID
@GetMapping("/{id}")
public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Long id) {
    return ResponseEntity.ok(categoryService.getCategoryById(id));
}

// CREATE CATEGORY
@PostMapping
public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO categoryDTO) {
    CategoryDTO createdCategory = categoryService.createCategory(categoryDTO);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdCategory);
}

// UPDATE CATEGORY
@PutMapping("/{id}")
public ResponseEntity<CategoryDTO> updateCategory(
        @PathVariable Long id,
        @Valid @RequestBody CategoryDTO categoryDTO) {
    return ResponseEntity.ok(categoryService.updateCategory(id, categoryDTO));
}

// DELETE CATEGORY
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
    categoryService.deleteCategory(id);
    return ResponseEntity.noContent().build();
}
}
