package com.example.ecommerce.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {
	List<Product> findByActiveTrue();
	
	List<Product> findByActiveTrueAndVendor_ActiveTrueAndNameContainingIgnoreCase(String name);	
	List<Product> findByVendor_Id(Long vendorId);
	
	List<Product> findByActiveTrueAndVendor_ActiveTrue();

}
