package com.example.usermanagement.repository;

import com.example.usermanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmailId(String emailId);
    boolean existsByUserName(String userName);
    boolean existsByMobileNumber(String mobileNumber);

}
