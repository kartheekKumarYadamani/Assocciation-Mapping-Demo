package org.belenits.assocciation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.belenits.assocciation.entity.Customer;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private Integer prodId;
    private String prodName;
    private String prodCategory;
    private Double prodPrice;
    private Customer customer;

}
