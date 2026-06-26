package org.belenits.assocciation.controller;

import lombok.extern.slf4j.Slf4j;
import org.belenits.assocciation.dto.CustomerDTO;
import org.belenits.assocciation.response.ApiResponse;
import org.belenits.assocciation.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/v1/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<CustomerDTO>> saveCustomer(@RequestBody CustomerDTO customerDTO) {
        log.info("Calling saveCustomer() with Id {}", customerDTO.getCustId());
        CustomerDTO result = customerService.saveCustomer(customerDTO);
        ApiResponse<CustomerDTO> response = new ApiResponse<>();
        response.setStatusCode(201);
        response.setMessage("Customer saved successfully");
        response.setData(result);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<CustomerDTO>>> getAllCustomers() {
        log.info("Calling getAllCustomers()");
        List<CustomerDTO> result = customerService.getAllCustomers();
        ApiResponse<List<CustomerDTO>> response = new ApiResponse<>();
        response.setStatusCode(200);
        response.setMessage("Customers fetched successfully");
        response.setData(result);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<ApiResponse<CustomerDTO>> getCustomer(@PathVariable Integer customerId) {
        log.info("Calling getCustomer() with Id {}", customerId);
        CustomerDTO result = customerService.getCustomer(customerId);
        ApiResponse<CustomerDTO> response = new ApiResponse<>();
        response.setStatusCode(200);
        response.setMessage("Customer fetched successfully");
        response.setData(result);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<ApiResponse<CustomerDTO>> updateCustomer(@PathVariable Integer customerId, @RequestBody CustomerDTO customerDTO) {
        log.info("Calling updateCustomer() with Id {}", customerDTO.getCustId());
        CustomerDTO result = customerService.updateCustomer(customerId, customerDTO);
        ApiResponse<CustomerDTO> response = new ApiResponse<>();
        response.setStatusCode(200);
        response.setMessage("Customer updated successfully");
        response.setData(result);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<ApiResponse<CustomerDTO>> deleteCustomer(@PathVariable Integer customerId) {
        log.info("Calling deleteCustomer() with Id {}", customerId);
        CustomerDTO result = customerService.deleteCustomer(customerId);
        ApiResponse<CustomerDTO> response = new ApiResponse<>();
        response.setStatusCode(200);
        response.setMessage("Customer deleted successfully");
        response.setData(result);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}


