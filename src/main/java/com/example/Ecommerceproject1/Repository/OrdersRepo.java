package com.example.Ecommerceproject1.Repository;

import com.example.Ecommerceproject1.Entity.orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersRepo extends JpaRepository<orders, Long> {
}