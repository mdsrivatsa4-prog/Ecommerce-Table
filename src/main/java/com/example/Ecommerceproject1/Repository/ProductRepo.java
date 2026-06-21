package com.example.Ecommerceproject1.Repository;

import com.example.Ecommerceproject1.Entity.products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<products, Long> {
}