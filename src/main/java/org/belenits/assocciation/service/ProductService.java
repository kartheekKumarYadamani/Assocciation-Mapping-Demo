package org.belenits.assocciation.service;

import lombok.extern.slf4j.Slf4j;
import org.belenits.assocciation.dto.ProductDTO;
import org.belenits.assocciation.entity.Product;
import org.belenits.assocciation.exception.ProductNotFoundException;
import org.belenits.assocciation.repository.ProductRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public ProductDTO saveProduct(ProductDTO productDTO) {
        log.info("Saving the Product in Database with Id {}", productDTO.getProdId());
        Product product = new Product();
        BeanUtils.copyProperties(productDTO, product);
        Product result = productRepository.save(product);
        log.info("Product saved successfully!");
        BeanUtils.copyProperties(result, productDTO);
        return productDTO;
    }

    public ProductDTO getProduct(Integer productId) {
        log.info("Fetching the products from database with Id {}", productId);
        ProductDTO productDTO = new ProductDTO();
        Product result = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException("Product Not Found with Id " + productId));
        BeanUtils.copyProperties(result, productDTO);
        log.info("Product fetched successfully!");
        return productDTO;
    }

    public List<ProductDTO> getAllProducts() {
        log.info("Fetching all products from database");
        List<Product> products = productRepository.findAll();
        List<ProductDTO> result = new ArrayList<>();
        for (Product product : products) {
            ProductDTO productDTO = new ProductDTO();
            BeanUtils.copyProperties(product, productDTO);
            result.add(productDTO);
        }
        log.info("All products fetched successfully");
        return result;
    }

    public ProductDTO updateProduct(Integer productId, ProductDTO productDTO) {
        log.info("Updating the product with Id {}", productId);
        if (!productRepository.existsById(productId)) {
            throw new ProductNotFoundException("Product not found with ID " + productId);
        }
        Product product=productRepository.findById(productId).orElseThrow(()->new ProductNotFoundException("Product not found with Id "+productId));
        BeanUtils.copyProperties(productDTO, product);
        product.setProdId(productId);
        Product result = productRepository.save(product);
        BeanUtils.copyProperties(result, productDTO);
        log.info("Product updated successfully!");
        return productDTO;
    }

    public ProductDTO deleteProduct(Integer productID) {
        log.info("Deleting the product with Id {}", productID);
        Product product = productRepository.findById(productID).orElseThrow(() -> new ProductNotFoundException("Product not found to delete with Id " + productID));
        product.setActive(false);
        Product result = productRepository.save(product);
        ProductDTO productDTO = new ProductDTO();
        BeanUtils.copyProperties(result, productDTO);
        log.info("Product deleted successfully");
        return productDTO;
    }
}
