
package com.example.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.ecommerce.Repo.ProductRepository;
import com.example.ecommerce.Repo.VendorRepository;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.entity.Vendor;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private VendorRepository vendorRepository;

    // Save product
    public Product saveProduct(Product product) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));

        Vendor vendor;

        if (isAdmin) {

            if (product.getVendor() == null ||
                    product.getVendor().getId() == null) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Vendor ID is required"
                );
            }

            Long vendorId = product.getVendor().getId();

            vendor = vendorRepository.findById(vendorId).orElse(null);

        } else {

            vendor = vendorRepository.findByUserUsername(username);
        }

        if (vendor == null || !vendor.isActive()) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Vendor not found or inactive"
            );
        }

        product.setVendor(vendor);

        return productRepository.save(product);
    }

    // Get all products
    public List<Product> getAllProducts() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));

        if (isAdmin) {
            return productRepository.findAll();
        }

        String username = authentication.getName();

        Vendor vendor = vendorRepository.findByUserUsername(username);

        if (vendor == null || !vendor.isActive()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Vendor is inactive or not found"
            );
        }

        return productRepository.findByVendor_Id(vendor.getId());
    }

    // View product by ID
    public Product getProductById(Long id) {

        Product product = productRepository.findById(id).orElse(null);

        if (product == null || !product.isActive()
                || product.getVendor() == null
                || !product.getVendor().isActive()) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not available"
            );
        }

        return product;
    }

    // Delete product
    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id).orElse(null);

        if (product == null) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found"
            );
        }

        checkProductOwnership(product);

        product.setActive(false);

        productRepository.save(product);
    }

    // Update product
    public Product updateProduct(Long id, Product updatedProduct) {

        Product existingProduct =
                productRepository.findById(id).orElse(null);

        if (existingProduct == null) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found"
            );
        }

        checkProductOwnership(existingProduct);

        existingProduct.setName(updatedProduct.getName());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setQuantity(updatedProduct.getQuantity());
        existingProduct.setImageUrl(updatedProduct.getImageUrl());

        return productRepository.save(existingProduct);
    }

    // Get active products
    public List<Product> getActiveProducts() {
        return productRepository.findByActiveTrueAndVendor_ActiveTrue();
    }

    // Search active products by name
    public List<Product> searchActiveProducts(String name) {
        return productRepository
                .findByActiveTrueAndVendor_ActiveTrueAndNameContainingIgnoreCase(name);
    }

    // Get products by vendor ID

public List<Product> getProductsByVendor(Long vendorId) {

    Authentication authentication =
            SecurityContextHolder.getContext().getAuthentication();

    boolean isAdmin = authentication.getAuthorities()
            .stream()
            .anyMatch(authority ->
                    authority.getAuthority().equals("ROLE_ADMIN"));

    if (isAdmin) {
        return productRepository.findByVendor_Id(vendorId);
    }

    String username = authentication.getName();

    Vendor vendor = vendorRepository.findByUserUsername(username);

    if (vendor == null || !vendor.isActive()) {
        throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Vendor is inactive or not found"
        );
    }

    if (!vendor.getId().equals(vendorId)) {
        throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "You cannot view another vendor's products"
        );
    }

    return productRepository.findByVendor_Id(vendorId);
}


    // Get active products from active vendors
    public List<Product> getProductsFromActiveVendors() {
        return productRepository.findByActiveTrueAndVendor_ActiveTrue();
    }

    // Check product ownership
 // Check product ownership
    private void checkProductOwnership(Product product) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));

        if (isAdmin) {
            return;
        }

        Vendor vendor = vendorRepository.findByUserUsername(username);

        if (vendor == null || !vendor.isActive()) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Inactive vendor cannot modify products"
            );
        }

        if (product.getVendor() == null ||
                !vendor.getId().equals(product.getVendor().getId())) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You are not allowed to modify this product"
            );
        }
    }
}