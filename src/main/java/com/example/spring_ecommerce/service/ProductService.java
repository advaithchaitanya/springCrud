package com.example.spring_ecommerce.service;

import com.example.spring_ecommerce.Entity.Product;
import com.example.spring_ecommerce.dto.ProductRequest;
import com.example.spring_ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class ProductService {
    @Autowired
    private ProductRepository productRepository;


    public Product createProduct(ProductRequest request){
        Optional<Product> isExist= productRepository.findByName(request.getName());
        if (isExist.isPresent()){
            throw new RuntimeException("Product already exists");
        }
        Product product=Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .build();
//        Product product= new Product();
//
//        product.setPrice(request.getPrice());
//        product.setDescription(request.getDescription());
        return productRepository.save(product);
    }
    public Product getProductById(String id){
        return productRepository
                .findById(id)
                .orElseThrow(()->new RuntimeException("Product not found"));
    }
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    public Product updateProduct(String id,ProductRequest request){
        Product isExistingProd=productRepository
                .findById(id)
                .orElseThrow(()->new RuntimeException("Product not found with id: "+id));
        isExistingProd.setName(request.getName());
        isExistingProd.setDescription(request.getDescription());
        isExistingProd.setPrice(request.getPrice());
        return productRepository.save(isExistingProd);
    }
    public void deleteById(String id){
        if (!productRepository.existsById(id)){
            throw new RuntimeException("Product does not Exist with id : "+ id);
        }
        productRepository.deleteById(id);
    }


}
