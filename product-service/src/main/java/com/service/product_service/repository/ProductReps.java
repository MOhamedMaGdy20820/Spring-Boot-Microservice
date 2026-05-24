package com.service.product_service.repository;

import com.service.product_service.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductReps extends MongoRepository <Product,String>{
}
