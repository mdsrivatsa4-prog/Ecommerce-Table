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
public class orders {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long oid;
    private String ostatus;
    private String oaddress;
    @ManyToOne
    @JoinColumn(name="user_uid")
    private User U1;

}
