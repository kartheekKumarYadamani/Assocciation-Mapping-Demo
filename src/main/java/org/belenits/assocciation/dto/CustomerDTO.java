package org.belenits.assocciation.dto;

import lombok.*;
import org.belenits.assocciation.entity.Product;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CustomerDTO {

    private Integer custId;
    private String custName;
    private String custEmail;
    private Integer custPhno;
    private String custLocation;
    private boolean isActive;
    private List<Integer> products;

}
