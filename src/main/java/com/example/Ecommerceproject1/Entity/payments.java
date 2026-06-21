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
@Table(name="payment")
public class payments {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long payid;
    private String pmethod;
    private String pstatus;
    @ManyToOne
    @JoinColumn(name="orders_oid")
    private orders o1;

}
