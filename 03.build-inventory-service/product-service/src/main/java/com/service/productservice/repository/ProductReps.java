package com.service.productservice.repository;

import com.service.productservice.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductReps extends MongoRepository <Product,String>{
}
