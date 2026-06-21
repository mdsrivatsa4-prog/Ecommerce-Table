package com.example.Ecommerceproject1.Controller;

import com.example.Ecommerceproject1.Entity.payments;
import com.example.Ecommerceproject1.Service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/fetch")
    public ResponseEntity<?> fetchAll() {
        try {
            return ResponseEntity.ok(paymentService.fetchAll());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/fetch/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            payments payment = paymentService.findById(id);

            if (payment != null) {
                return ResponseEntity.ok(payment);
            }

            return ResponseEntity.badRequest().body("Payment not found");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/insert")
    public ResponseEntity<?> insert(@RequestBody payments p1) {
        try {
            return ResponseEntity.ok(paymentService.insert(p1));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody payments p1) {

        try {
            return ResponseEntity.ok(paymentService.update(id, p1));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        try {
            return ResponseEntity.ok(paymentService.delete(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken token) {
        return token;
    }
}