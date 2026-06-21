package com.example.Ecommerceproject1.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cart {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long cid;
    @ManyToOne
    @JoinColumn(name="user_uid")
    private User U1;
    @ManyToOne
    @JoinColumn(name="product_pid")
    private products p1;
    private Integer quantity;

}
