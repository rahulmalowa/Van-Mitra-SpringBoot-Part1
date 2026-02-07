package com.example.Van.Mitra.Repository;

import com.example.Van.Mitra.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Long> {
    List<User> findByRoleAndApproved(String role, boolean approved);

}
