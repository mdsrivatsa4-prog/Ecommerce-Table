package com.example.Ecommerceproject1.Service;

import com.example.Ecommerceproject1.Entity.orders;
import com.example.Ecommerceproject1.Repository.OrdersRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdersService {

    private final OrdersRepo ordersRepo;

    public OrdersService(OrdersRepo ordersRepo) {
        this.ordersRepo = ordersRepo;
    }

    public List<orders> fetchAll() {
        return ordersRepo.findAll();
    }

    public orders findById(Long id) {
        return ordersRepo.findById(id).orElse(null);
    }

    public orders insert(orders o1) {
        return ordersRepo.save(o1);
    }

    public orders update(Long id, orders o1) {

        orders o = ordersRepo.findById(id).orElse(null);

        if (o != null) {
            o.setOstatus(o1.getOstatus());
            o.setOaddress(o1.getOaddress());
            o.setU1(o1.getU1());

            return ordersRepo.save(o);
        }

        return null;
    }

    public String delete(Long id) {

        if (ordersRepo.existsById(id)) {
            ordersRepo.deleteById(id);
            return "Order deleted successfully";
        }

        return "Order not found";
    }
}