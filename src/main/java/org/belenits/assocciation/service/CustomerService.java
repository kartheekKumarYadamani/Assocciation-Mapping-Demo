package org.belenits.assocciation.service;

import lombok.extern.slf4j.Slf4j;
import org.belenits.assocciation.dto.CustomerDTO;
import org.belenits.assocciation.entity.Customer;
import org.belenits.assocciation.exception.CustomerNotFoundException;
import org.belenits.assocciation.repository.CustomerRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public CustomerDTO saveCustomer(CustomerDTO customerDTO) {
        log.info("Saving the customer in Database with Id {}", customerDTO.getCustId());
        Customer customer = new Customer();
        BeanUtils.copyProperties(customerDTO, customer);
        Customer result = customerRepository.save(customer);
        log.info("Customer saved successfully!");
        BeanUtils.copyProperties(result, customerDTO);
        return customerDTO;
    }

    public CustomerDTO getCustomer(Integer customerId) {
        log.info("Fetching the customers from database with Id {}", customerId);
        CustomerDTO customerDTO = new CustomerDTO();
        Customer result = customerRepository.findById(customerId).orElseThrow(() -> new CustomerNotFoundException("Customer Not Found with Id " + customerId));
        BeanUtils.copyProperties(result, customerDTO);
        log.info("Customer fetched successfully!");
        return customerDTO;
    }

    public List<CustomerDTO> getAllCustomers() {
        log.info("Fetching all customers from database");
        List<Customer> customers = customerRepository.findAll();
        List<CustomerDTO> result = new ArrayList<>();
        for (Customer customer : customers) {
            CustomerDTO customerDTO = new CustomerDTO();
            BeanUtils.copyProperties(customer, customerDTO);
            result.add(customerDTO);
        }
        log.info("All customers fetched successfully");
        return result;
    }

    public CustomerDTO updateCustomer(Integer customerId, CustomerDTO customerDTO) {
        log.info("Updating the customer with Id {}", customerId);
        if (!customerRepository.existsById(customerId)) {
            throw new CustomerNotFoundException("Customer not found with ID " + customerId);
        }
        Customer customer = new Customer();
        BeanUtils.copyProperties(customerDTO, customer);
        Customer result = customerRepository.save(customer);
        BeanUtils.copyProperties(result, customerDTO);
        log.info("Customer updated successfully!");
        return customerDTO;
    }

    public CustomerDTO deleteCustomer(Integer customerId) {
        log.info("Deleting the customer with Id {}", customerId);
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new CustomerNotFoundException("Customer not found to delete with Id " + customerId));
        customer.setActive(false);
        Customer result = customerRepository.save(customer);
        CustomerDTO customerDTO = new CustomerDTO();
        BeanUtils.copyProperties(result, customerDTO);
        log.info("Customer deleted successfully");
        return customerDTO;
    }
}
