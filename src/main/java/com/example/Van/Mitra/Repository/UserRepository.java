package com.example.Van.Mitra.Repository;

import com.example.Van.Mitra.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
//
public interface UserRepository extends JpaRepository<User,Long> {
//    List<User> findByRoleAndApproved(String role, boolean approved);
//    Optional<User> findByUsername(String username);
//existsByEmailId
boolean existsByEmailId(String emailId);
boolean existsByPhone(String phone);
   Optional<User> findByEmailId(String emailId);
  Optional<User> findByPhone(String phone);
    Optional<User> findById(long id);

    //Optional<User> findByIdentifier(String identifier);
}
