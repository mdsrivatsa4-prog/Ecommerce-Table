package com.example.Ecommerceproject1.Service;

import com.example.Ecommerceproject1.Entity.Cart;
import com.example.Ecommerceproject1.Repository.CartRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepo cartRepo;

    public CartService(CartRepo cartRepo) {
        this.cartRepo = cartRepo;
    }

    public List<Cart> cartdetails() {
        return cartRepo.findAll();
    }

    public Cart findbyId(Long id) {
        return cartRepo.findById(id).orElse(null);
    }

    public Cart insertdata(Cart c) {
        return cartRepo.save(c);
    }

    public Cart update(Long id, Cart c1) {

        Cart c = cartRepo.findById(id).orElse(null);

        if (c != null) {
            c.setU1(c1.getU1());
            c.setP1(c1.getP1());
            c.setQuantity(c1.getQuantity());

            return cartRepo.save(c);
        }

        return null;
    }

    public String delete(Long id) {

        if (cartRepo.existsById(id)) {
            cartRepo.deleteById(id);
            return "Cart item deleted successfully";
        }

        return "Cart item not found";
    }
}