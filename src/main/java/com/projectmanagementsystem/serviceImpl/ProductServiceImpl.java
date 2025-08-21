package com.projectmanagementsystem.serviceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.projectmanagementsystem.entity.Product;
import com.projectmanagementsystem.repository.ProductRepository;
import com.projectmanagementsystem.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductRepository productRepository;

	@Override
	public Page<Product> getAllProducts(Pageable pageable) {
		return productRepository.findAll(pageable);
	}

	@Override
	public Optional<Product> getProductById(String id) {
		return productRepository.findById(id);
	}

	@Override
	public Product createProduct(Product product) {
		return productRepository.save(product);
	}

	@Override
	public Optional<Product> updateProduct(String id, Product updatedProduct) {
		return productRepository.findById(id).map(existing -> {
			existing.setName(updatedProduct.getName());
			existing.setDescription(updatedProduct.getDescription());
			existing.setPrice(updatedProduct.getPrice());
			existing.setQuantity(updatedProduct.getQuantity());
			return productRepository.save(existing);
		});
	}

	@Override
	public void deleteProduct(String id) {
		productRepository.deleteById(id);
	}
}
