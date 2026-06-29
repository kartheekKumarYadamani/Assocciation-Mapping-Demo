package org.belenits.assocciation.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer prodId;
    private String prodName;
    private String prodCategory;
    private Double prodPrice;
    private boolean isActive;

    @ManyToOne
    @JoinColumn(name="custId",referencedColumnName = "custId")
    private Customer customer;


    @Override
    public String toString() {
        return "Product{" +
                "prodId=" + prodId +
                ", prodName='" + prodName + '\'' +
                ", prodCategory='" + prodCategory + '\'' +
                ", prodPrice=" + prodPrice +
                ", isActive=" + isActive +
                '}';
    }
}
