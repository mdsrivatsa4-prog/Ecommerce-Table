package com.example.Ecommerceproject1.Service;

import com.example.Ecommerceproject1.Entity.User;
import com.example.Ecommerceproject1.Repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public List<User> userdetails() {
        return userRepo.findAll();
    }

    public User Byid(Long id) {
        return userRepo.findById(id).orElse(null);
    }

    public User insertdata(User user) {
        return userRepo.save(user);
    }

    public User update(Long id, User user1) {

        User m = userRepo.findById(id).orElse(null);
        return userRepo.save(m);
    }

    public String delete(Long id) {

        User user = userRepo.findById(id).orElse(null);

        if (user != null) {
            userRepo.deleteById(id);
            return "Data deleted successfully";
        }

        return "User not found";
    }
}