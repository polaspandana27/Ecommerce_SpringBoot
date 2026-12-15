package com.example.ecommerce.controller;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.ecommerce.entity.User;
import com.example.ecommerce.entity.Vendor;
import com.example.ecommerce.service.VendorService;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Valid;
import jakarta.validation.Validator;
@RestController
@RequestMapping("/vendors")
public class VendorController {

    @Autowired
    private VendorService vendorService;
    
    @Autowired
    private Validator validator;
    
    @PostMapping
    
    public Vendor addVendor(@RequestBody Map<String, Object> request) {

        User user = new User();

        user.setUsername((String) request.get("username"));
        user.setPassword((String) request.get("password"));
        user.setEmail((String) request.get("email"));

        Vendor vendor = new Vendor();

        vendor.setBusinessName((String) request.get("businessName"));
        vendor.setPhone((String) request.get("phone"));
        vendor.setAddress((String) request.get("address"));
        
        Set<ConstraintViolation<Vendor>> violations =
                validator.validate(vendor);

        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
        Set<ConstraintViolation<User>> userViolations =
                validator.validate(user);

        if (!userViolations.isEmpty()) {
            throw new ConstraintViolationException(userViolations);
        }
        
        System.out.println("Username: " + user.getUsername());
        System.out.println("Password received: " + (user.getPassword() != null));
        System.out.println("Email: " + user.getEmail());
        
        if (user.getUsername() == null || user.getUsername().isBlank()
                || user.getPassword() == null || user.getPassword().isBlank()
                || user.getEmail() == null || user.getEmail().isBlank()) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Username, password and email are required"
            );
        }

        return vendorService.createVendor(user, vendor);
    }
    
    @GetMapping
    public List<Vendor> getAllVendors() {
        return vendorService.getAllVendors();
    }
    
    @GetMapping("/{id}")
    public Vendor getVendorById(@PathVariable Long id) {
        return vendorService.getVendorById(id);
    }
    
    @PutMapping("/{id}")
    public Vendor updateVendor(@PathVariable Long id, @Valid @RequestBody Vendor vendor) {
        Vendor existingVendor = vendorService.getVendorById(id);

        if (existingVendor != null) {
            existingVendor.setBusinessName(vendor.getBusinessName());
            existingVendor.setPhone(vendor.getPhone());
            existingVendor.setAddress(vendor.getAddress());

            return vendorService.saveVendor(existingVendor);
        }

        return null;
    }
    
    @PutMapping("/deactivate/{id}")
    public Vendor deactivateVendor(@PathVariable Long id) {
        return vendorService.deactivateVendor(id);
    }
    
    @PostMapping("/create")
    public Vendor createVendor(@RequestBody Map<String, Object> request) {

        User user = new User();

        user.setUsername((String) request.get("username"));
        user.setPassword((String) request.get("password"));
        user.setEmail((String) request.get("email"));

        Vendor vendor = new Vendor();

        vendor.setBusinessName((String) request.get("businessName"));
        vendor.setPhone((String) request.get("phone"));
        vendor.setAddress((String) request.get("address"));

        Set<ConstraintViolation<Vendor>> violations =
                validator.validate(vendor);

        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }

        Set<ConstraintViolation<User>> userViolations =
                validator.validate(user);

        if (!userViolations.isEmpty()) {
            throw new ConstraintViolationException(userViolations);
        }

        return vendorService.createVendor(user, vendor);
    }

}
