package org.belenits.assocciation.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Customer{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer custId;
    private String custName;
    private String custEmail;
    private Integer custPhno;
    private String custLocation;
    private boolean isActive;

    @OneToMany(mappedBy ="customer",cascade = CascadeType.ALL)
    private List<Product> products;


    @Override
    public String toString() {
        return "Customer{" +
                "custId=" + custId +
                ", custName='" + custName + '\'' +
                ", custEmail='" + custEmail + '\'' +
                ", custPhno=" + custPhno +
                ", custLocation='" + custLocation + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}