package com.example.spring_ecommerce.controller;

import com.example.spring_ecommerce.Entity.Item;
import com.example.spring_ecommerce.dto.ItemRequest;
import com.example.spring_ecommerce.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {
    @Autowired
    private ItemService itemService;
    @GetMapping
    public ResponseEntity<List<Item>> getAllItems(){
        return new ResponseEntity<>(itemService.getAllItems(), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable String id){
        return new ResponseEntity<>(itemService.getItemById(id),HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItemById(@PathVariable String id, @RequestBody ItemRequest request){
        Item item=itemService.updateItem(id,request);
        return ResponseEntity.ok(item);
    }
    @PostMapping
    public ResponseEntity<Item> createItem(@RequestBody ItemRequest request){
        return new ResponseEntity<>(itemService.createItem(request),HttpStatus.CREATED);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable String id){
        itemService.deleteItem(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
