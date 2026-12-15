package com.example.ecommerce.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTest {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder();

        String encodedPassword = encoder.encode("Vendor@123");

        System.out.println(encodedPassword);
    }
}
