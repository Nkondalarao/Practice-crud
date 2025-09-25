package com.example.Pratice.controller;

import com.example.Pratice.model.Menu;
import com.example.Pratice.service.menuservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController

public class



Menucontroller {
    @Autowired
    public menuservice service;

    @GetMapping("/menu")
    public List<Menu> getMenu(){
        return service.getallmenus();
    }
    @PostMapping("/addmenu")
    public void postment(@RequestBody Menu ln){
        service.Addmenu(ln);
    }
    @GetMapping("/menu/{menuid}")
    public Optional<Menu> getmenubyid(@PathVariable int menuid){
        return service.getmenubyid(menuid);
 }
    @PutMapping ("/addmenu/{menuid}")
    public void postment(@RequestParam String fooditem,@RequestParam int cost,@PathVariable int menuid){
        service.updatemenu(fooditem,cost,menuid);
    }

@DeleteMapping("/menu/{menuid}")
    public void Deletemenu(@PathVariable int menuid){
        service.deletemenu(menuid);
}
}
