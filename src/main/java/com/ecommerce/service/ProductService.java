package com.ecommerce.service;

import com.ecommerce.dto.ProductRequest;
import com.ecommerce.dto.ProductResponse;
import com.ecommerce.entity.Product;
import com.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // 🔥 INTERNAL METHOD (ENTITY FETCH)
    private Product findProductEntity(Integer id) {

        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // ✅ GET ALL PRODUCTS (still entity for now)
    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    // ✅ GET PRODUCT BY ID (RETURN DTO)
    public ProductResponse getProductById(Integer id) {

        Product product = findProductEntity(id);

        return ProductResponse.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .createdBy(product.getCreatedBy())
                .build();
    }

    // ✅ CREATE PRODUCT
    public ProductResponse createProduct(ProductRequest request) {

        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setCreatedBy(request.getCreatedBy());
        product.setCreatedOn(LocalDateTime.now());

        Product saved = productRepository.save(product);

        return ProductResponse.builder()
                .id(saved.getId())
                .productName(saved.getProductName())
                .createdBy(saved.getCreatedBy())
                .build();
    }

    // ✅ UPDATE PRODUCT
    public Product updateProduct(Integer id, Product request) {

        Product product = findProductEntity(id);

        product.setProductName(request.getProductName());
        product.setModifiedOn(LocalDateTime.now());

        return productRepository.save(product);
    }

    // ✅ DELETE PRODUCT
    public void deleteProduct(Integer id) {
        productRepository.deleteById(id);
    }
}