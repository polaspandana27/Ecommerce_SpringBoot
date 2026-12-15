package com.example.ecommerce.controller;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce.entity.Customer;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.service.CustomerService;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Valid;
import jakarta.validation.Validator;
@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;
    
    @Autowired
    private Validator validator;
    
    @PostMapping
    public Customer addCustomer(@Valid @RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }
    
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }
    
    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }
    
    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id,@Valid  @RequestBody Customer customer) {

        Customer existingCustomer = customerService.getCustomerById(id);

        if (existingCustomer != null) {

            existingCustomer.setFullName(customer.getFullName());
            existingCustomer.setPhone(customer.getPhone());
            existingCustomer.setAddress(customer.getAddress());

            return customerService.saveCustomer(existingCustomer);
        }

        return null;
    }
    
    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return "Customer deleted successfully";
    }
    
    @PostMapping("/register")
    public Customer registerCustomer(@RequestBody Map<String, Object> request) {

        User user = new User();

        user.setUsername((String) request.get("username"));
        user.setPassword((String) request.get("password"));
        user.setEmail((String) request.get("email"));

        Customer customer = new Customer();

        customer.setFullName((String) request.get("fullName"));
        customer.setPhone((String) request.get("phone"));
        customer.setAddress((String) request.get("address"));
        
        Set<ConstraintViolation<Customer>> violations =
                validator.validate(customer);

        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
        
        Set<ConstraintViolation<User>> userViolations =
                validator.validate(user);

        if (!userViolations.isEmpty()) {
            throw new ConstraintViolationException(userViolations);
        }

        return customerService.registerCustomer(user, customer);
    }

}
