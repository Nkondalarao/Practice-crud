package com.example.Pratice.service;


import com.example.Pratice.model.Menu;
import com.example.Pratice.repo.Menurepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class menuservice {
    @Autowired
    public Menurepo repo;

    public List<Menu> getallmenus() {
        return repo.findAll();
    }

    public void Addmenu(Menu ln) {
        repo.save(ln);
    }

    public Optional<Menu> getmenubyid(int menuid) {
        return repo.findById(menuid);
    }

    public void updatemenu(String fooditem, int cost, int menuid) {
        Optional<Menu> oldmenu=repo.findById(menuid);
        oldmenu.get().setFooditem(fooditem);
        oldmenu.get().setCost(cost);
        repo.save(oldmenu.get());
    }

    public void deletemenu(int menuid) {
        repo.deleteById(menuid);
    }
}
