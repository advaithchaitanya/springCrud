package com.example.spring_ecommerce.service;

import com.example.spring_ecommerce.Entity.Item;
import com.example.spring_ecommerce.dto.ItemRequest;
import com.example.spring_ecommerce.repository.ItemRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {
    @Autowired
    private ItemRespository itemRespository;


    public Item createItem(ItemRequest request){
        Optional<Item> isExist=itemRespository.findByName(request.getName());
        if (isExist.isPresent()){
            throw new RuntimeException("Book Already Exists bro");
        }
        Item item=Item.builder()
                .name(request.getName())
                .description(request.getDescription())
                .vendorName(request.getVendorName())
                .category(request.getCategory())
                .build();
        return itemRespository.save(item);

    }
    public List<Item> getAllItems(){
        return itemRespository.findAll();
    }
    public Item getItemById(String id){
        return itemRespository.findById(id).orElseThrow(()-> new RuntimeException("Does not exist with id "+id));
    }
    public Item updateItem(String id,ItemRequest request){
        Item isExists=itemRespository.findById(id).orElseThrow(()-> new RuntimeException("error id:"+id));
        isExists.setName(request.getName());
        isExists.setDescription(request.getDescription());
        isExists.setVendorName(request.getVendorName());
        isExists.setCategory(request.getCategory());
        return itemRespository.save(isExists);



    }
    public void deleteItem(String id){
        if (!itemRespository.existsById(id)){
            throw new RuntimeException("Does not exists");
        }
        itemRespository.deleteById(id);
    }


}
