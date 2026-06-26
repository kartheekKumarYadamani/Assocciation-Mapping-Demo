package org.belenits.assocciation.controller;

import lombok.extern.slf4j.Slf4j;
import org.belenits.assocciation.dto.ProductDTO;
import org.belenits.assocciation.response.ApiResponse;
import org.belenits.assocciation.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/v1/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<ProductDTO>> saveProduct(@RequestBody ProductDTO productDTO) {
        log.info("Calling saveProduct() with Id {}", productDTO.getProdId());
        ProductDTO result = productService.saveProduct(productDTO);
        ApiResponse<ProductDTO> response = new ApiResponse<>();
        response.setStatusCode(201);
        response.setMessage("Product saved successfully");
        response.setData(result);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getAllProducts() {
        log.info("Calling getAllProducts()");
        List<ProductDTO> result = productService.getAllProducts();
        ApiResponse<List<ProductDTO>> response = new ApiResponse<>();
        response.setStatusCode(200);
        response.setMessage("Products fetched successfully");
        response.setData(result);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse<ProductDTO>> getProduct(@PathVariable Integer productId) {
        log.info("Calling getProduct() with Id {}", productId);
        ProductDTO result = productService.getProduct(productId);
        ApiResponse<ProductDTO> response = new ApiResponse<>();
        response.setStatusCode(200);
        response.setMessage("Product fetched successfully");
        response.setData(result);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ApiResponse<ProductDTO>> updateProduct(@PathVariable Integer productId, @RequestBody ProductDTO productDTO) {
        log.info("Calling updateProduct() with Id {}", productDTO.getProdId());
        ProductDTO result = productService.updateProduct(productId, productDTO);
        ApiResponse<ProductDTO> response = new ApiResponse<>();
        response.setStatusCode(200);
        response.setMessage("Product updated successfully");
        response.setData(result);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<ApiResponse<ProductDTO>> deleteProduct(@PathVariable Integer productId) {
        log.info("Calling deleteProduct() with Id {}", productId);
        ProductDTO result = productService.deleteProduct(productId);
        ApiResponse<ProductDTO> response = new ApiResponse<>();
        response.setStatusCode(200);
        response.setMessage("Product deleted successfully");
        response.setData(result);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
