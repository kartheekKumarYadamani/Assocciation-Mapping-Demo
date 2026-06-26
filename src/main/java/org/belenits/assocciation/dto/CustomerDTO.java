package org.belenits.assocciation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.belenits.assocciation.entity.Product;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {

    private Integer custId;
    private String custName;
    private String custEmail;
    private Integer custPhno;
    private String custLocation;
    private List<Product> products;

}
