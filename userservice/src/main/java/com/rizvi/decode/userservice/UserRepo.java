package com.rizvi.decode.userservice;

import com.rizvi.decode.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> { // Adjust User and Long to your entity and ID type
    // Add custom query methods if needed
}
