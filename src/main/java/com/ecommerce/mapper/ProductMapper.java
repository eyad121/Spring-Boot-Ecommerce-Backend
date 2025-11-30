package com.ecommerce.mapper;

import com.ecommerce.dto.ProductDTO;
import com.ecommerce.entity.Category;
import com.ecommerce.entity.Product;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    // GET
    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    ProductDTO toDTO(Product product);

    // POST
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    Product toEntity(ProductDTO dto, @Context Category category);

    // PUT
    @Mapping(target = "id", ignore = true)           // ID must not be changed
    @Mapping(target = "category", ignore = true)     // ignore the DTO field, it doesn’t exist
    void updateEntityFromDTO(ProductDTO dto, @MappingTarget Product product, @Context Category category);

    @AfterMapping
    default void assignCategory(ProductDTO dto, @MappingTarget Product product, @Context Category category) {
        product.setCategory(category);
    }
}
