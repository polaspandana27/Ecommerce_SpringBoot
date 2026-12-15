package com.example.ecommerce.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ecommerce.entity.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, Long> {


	Vendor findByUserUsername(String username);

}
