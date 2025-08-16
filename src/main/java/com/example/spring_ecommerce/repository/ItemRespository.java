package com.example.spring_ecommerce.repository;


import com.example.spring_ecommerce.Entity.Item;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ItemRespository extends JpaRepository<Item,String > {
    Optional<Item> findByName(String name);


}
