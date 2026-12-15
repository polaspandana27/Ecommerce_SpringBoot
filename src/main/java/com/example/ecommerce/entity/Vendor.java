
package com.example.ecommerce.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "vendors")
@Data
@NoArgsConstructor
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Business name is required")
    @Size(min = 3, max = 100, message = "Business name must be between 3 and 100 characters")
    @Column(length = 255)

    private String businessName;

    @NotBlank(message = "Vendor phone number is required")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Enter a valid 10-digit Indian mobile number")
    private String phone;

    @NotBlank(message = "Vendor address is required")
    @Size(min = 5, max = 200, message = "Vendor address must be between 5 and 200 characters")
    @Column(length = 255)

    private String address;
    
    private boolean active = true;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;
}

