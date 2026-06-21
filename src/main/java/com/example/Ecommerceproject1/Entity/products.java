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
@Table(name="product")
public class products {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long pid;
    private String pcategory;
    private String pdescription;
    private Long price;

}