package com.example.Ecommerceproject1.Repository;

import com.example.Ecommerceproject1.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {

}