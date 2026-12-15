
package com.example.ecommerce.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ecommerce.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	User findByUsername(String username);

}


