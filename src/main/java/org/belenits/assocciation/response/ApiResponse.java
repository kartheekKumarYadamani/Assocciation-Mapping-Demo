package org.belenits.assocciation.response;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ApiResponse<T> {
    private Integer statusCode;
    private String message;
    private T data;
}

