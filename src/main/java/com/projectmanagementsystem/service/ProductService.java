package com.projectmanagementsystem.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.projectmanagementsystem.entity.Product;

public interface ProductService {
	Page<Product> getAllProducts(Pageable pageable);

	Optional<Product> getProductById(String id);

	Product createProduct(Product product);

	Optional<Product> updateProduct(String id, Product updatedProduct);

	void deleteProduct(String id);
}
