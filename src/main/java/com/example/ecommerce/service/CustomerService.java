
package com.example.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.ecommerce.Repo.CustomerRepository;
import com.example.ecommerce.entity.Customer;
import com.example.ecommerce.entity.User;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }
    
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
    
    @Transactional
    public Customer registerCustomer(User user, Customer customer) {

        // Check duplicate username
    	if (userService.getUserByUsername(user.getUsername()) != null) {
    	    throw new ResponseStatusException(
    	        HttpStatus.CONFLICT,
    	        "Username already exists"
    	    );
    	}

        // Assign CUSTOMER role
        user.setRole("CUSTOMER");

        // Enable account
        user.setEnabled(true);

        // Encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Save user
        User savedUser = userService.saveUser(user);

        // Connect customer with user
        customer.setUser(savedUser);

        // Save customer
        return customerRepository.save(customer);
    }
}

