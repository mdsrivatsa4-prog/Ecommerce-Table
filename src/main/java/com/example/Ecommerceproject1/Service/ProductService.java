package com.example.Ecommerceproject1.Service;

import com.example.Ecommerceproject1.Entity.products;
import com.example.Ecommerceproject1.Repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepo productRepo;

    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public List<products> productdetails() {
        return productRepo.findAll();
    }

    public products byId(Long id) {
        return productRepo.findById(id).orElse(null);
    }

    public products insertdata(products product) {
        return productRepo.save(product);
    }

    public products update(Long id, products product1) {

        products product = productRepo.findById(id).orElse(null);
        return productRepo.save(product);
    }

    public String delete(Long id) {

        if (productRepo.existsById(id)) {
            productRepo.deleteById(id);
            return "Product deleted successfully";
        }

        return "Product not found";
    }
}