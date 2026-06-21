package com.example.Ecommerceproject1.Controller;

import com.example.Ecommerceproject1.Entity.Cart;
import com.example.Ecommerceproject1.Service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/fetch")
    public ResponseEntity<?> cartdetails() {
        try {
            return ResponseEntity.ok(cartService.cartdetails());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/fetch/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            Cart cart = cartService.findbyId(id);

            if (cart != null) {
                return ResponseEntity.ok(cart);
            }

            return ResponseEntity.badRequest().body("Cart item not found");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/insert")
    public ResponseEntity<?> insert(@RequestBody Cart c1) {
        try {
            return ResponseEntity.ok(cartService.insertdata(c1));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody Cart c1) {

        try {
            return ResponseEntity.ok(cartService.update(id, c1));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        try {
            return ResponseEntity.ok(cartService.delete(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken token) {
        return token;
    }
}