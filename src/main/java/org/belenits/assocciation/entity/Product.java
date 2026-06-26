package org.belenits.assocciation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer prodId;
    private String prodName;
    private String prodCategory;
    private Double prodPrice;
    private boolean isActive;

    @ManyToOne
    @JoinColumn(name="customer_id")
    private Customer customer;
}
