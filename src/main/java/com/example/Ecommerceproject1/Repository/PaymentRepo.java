package com.example.Ecommerceproject1.Repository;

import com.example.Ecommerceproject1.Entity.payments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepo extends JpaRepository<payments, Long> {
}