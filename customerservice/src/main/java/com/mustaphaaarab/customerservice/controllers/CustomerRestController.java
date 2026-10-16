package com.mustaphaaarab.customerservice.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mustaphaaarab.customerservice.entities.Customer;
import com.mustaphaaarab.customerservice.service.CustomerService;
 
@RestController 
public class CustomerRestController {
    private CustomerService customerService;

    public CustomerRestController(CustomerService customerService) {
        this.customerService = customerService;
    }
    
    @GetMapping ("/customers")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }
    
    @GetMapping ("/customers/{id}")
    public Customer findCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    @PostMapping ("/customers")
    public Customer saveCustomer(Customer customer) {
        return customerService.saveCustomer(customer);
    }

    @DeleteMapping ("/customers/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
    }


}
