package com.example.Pratice.repo;

import com.example.Pratice.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Menurepo extends JpaRepository<Menu,Integer> {
}
