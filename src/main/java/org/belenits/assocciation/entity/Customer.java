package org.belenits.assocciation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Customer{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer custId;
    private String custName;
    private String custEmail;
    private Integer custPhno;
    private String custLocation;
    private boolean isActive;

    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
    private List<Product> products;

}