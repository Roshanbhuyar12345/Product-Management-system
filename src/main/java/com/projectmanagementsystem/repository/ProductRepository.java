package com.projectmanagementsystem.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.projectmanagementsystem.entity.Product;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {

}
