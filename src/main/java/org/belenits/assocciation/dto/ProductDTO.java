package org.belenits.assocciation.dto;

import lombok.*;
import org.belenits.assocciation.entity.Customer;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductDTO {

    private Integer prodId;
    private String prodName;
    private String prodCategory;
    private Double prodPrice;

}
