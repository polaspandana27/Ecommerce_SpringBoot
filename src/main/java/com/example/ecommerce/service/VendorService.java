
package com.example.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.ecommerce.Repo.VendorRepository;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.entity.Vendor;

@Service
public class VendorService {

    @Autowired
    private VendorRepository vendorRepository;
    
    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Vendor saveVendor(Vendor vendor) {
        return vendorRepository.save(vendor);
    }

    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }

    public Vendor getVendorById(Long id) {
        return vendorRepository.findById(id).orElse(null);
    }

    public Vendor deactivateVendor(Long id) {

        Vendor vendor = vendorRepository.findById(id).orElse(null);

        if (vendor == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Vendor not found");
        }

        vendor.setActive(false);

        if (vendor.getUser() != null) {
            vendor.getUser().setEnabled(false);
            userService.saveUser(vendor.getUser());
        }

        return vendorRepository.save(vendor);
    }
    
    @Transactional
    public Vendor createVendor(User user, Vendor vendor) {

        if (userService.getUserByUsername(user.getUsername()) != null) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Username already exists"
            );
        }

        user.setRole("VENDOR");
        user.setEnabled(true);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        User savedUser = userService.saveUser(user);

        vendor.setUser(savedUser);

        return vendorRepository.save(vendor);
    }
    public Vendor updateVendor(Long id, Vendor updatedVendor) {

        Vendor existingVendor = vendorRepository.findById(id).orElse(null);

        if (existingVendor != null) {

            existingVendor.setBusinessName(updatedVendor.getBusinessName());
            existingVendor.setPhone(updatedVendor.getPhone());
            existingVendor.setAddress(updatedVendor.getAddress());

            return vendorRepository.save(existingVendor);
        }

        return null;
    }
}

