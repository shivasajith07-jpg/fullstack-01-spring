package com.unnathy.learning_fullstack;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MenuItemController {

    private MenuItemRepository menuItemRepository;

    public MenuItemController(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }


    @GetMapping("/menu/{name}")
    public List<MenuItem> getname(@PathVariable String name){
        return menuItemRepository.findByname(name);
    }

    @PostMapping
    public void createMenu(@RequestBody MenuItem menuItem) {
        menuItemRepository.save(menuItem);
    }

}