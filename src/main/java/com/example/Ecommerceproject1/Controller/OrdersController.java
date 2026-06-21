package com.example.Ecommerceproject1.Controller;

import com.example.Ecommerceproject1.Entity.orders;
import com.example.Ecommerceproject1.Service.OrdersService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrdersController {

    private final OrdersService ordersService;

    public OrdersController(OrdersService ordersService) {
        this.ordersService = ordersService;
    }

    @GetMapping("/fetch")
    public ResponseEntity<?> fetchAll() {
        try {
            return ResponseEntity.ok(ordersService.fetchAll());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/fetch/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            orders o = ordersService.findById(id);

            if (o != null) {
                return ResponseEntity.ok(o);
            }

            return ResponseEntity.badRequest().body("Order not found");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/insert")
    public ResponseEntity<?> insert(@RequestBody orders o1) {
        try {
            return ResponseEntity.ok(ordersService.insert(o1));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody orders o1) {

        try {
            return ResponseEntity.ok(ordersService.update(id, o1));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        try {
            return ResponseEntity.ok(ordersService.delete(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken token) {
        return token;
    }
}