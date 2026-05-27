package com.unnathy.learning_fullstack.customer;

import java.util.List;
import org.springframework.web.bind.annotation.*;


@RestController
public class ItemLineController {
    private final ItemLineRepo item_lineRepo;
    public ItemLineController(ItemLineRepo itemLineRepo){
        this.item_lineRepo = itemLineRepo;
    }

   @GetMapping("/ItemLine")
    public List<ItemLine> getItemline(){
        return item_lineRepo.findAll();
   }


}