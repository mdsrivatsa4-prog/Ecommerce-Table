package com.example.Ecommerceproject1.Service;

import com.example.Ecommerceproject1.Entity.payments;
import com.example.Ecommerceproject1.Repository.PaymentRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepo paymentRepo;

    public PaymentService(PaymentRepo paymentRepo) {
        this.paymentRepo = paymentRepo;
    }

    public List<payments> fetchAll() {
        return paymentRepo.findAll();
    }

    public payments findById(Long id) {
        return paymentRepo.findById(id).orElse(null);
    }

    public payments insert(payments p1) {
        return paymentRepo.save(p1);
    }

    public payments update(Long id, payments p1) {

        payments p = paymentRepo.findById(id).orElse(null);

        if (p != null) {
            p.setPmethod(p1.getPmethod());
            p.setPstatus(p1.getPstatus());
            p.setO1(p1.getO1());

            return paymentRepo.save(p);
        }

        return null;
    }

    public String delete(Long id) {

        if (paymentRepo.existsById(id)) {
            paymentRepo.deleteById(id);
            return "Payment deleted successfully";
        }

        return "Payment not found";
    }
}