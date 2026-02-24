package com.ecommerce.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.entity.Product;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    
    public List<Product> searchByKeyword(String keyword) 
    {
        if (keyword == null || keyword.isEmpty()) 
        {
            return List.of(); 
        }
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }
}