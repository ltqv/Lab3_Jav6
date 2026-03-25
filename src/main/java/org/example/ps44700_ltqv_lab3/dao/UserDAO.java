package org.example.ps44700_ltqv_lab3.dao;


import org.example.ps44700_ltqv_lab3.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserDAO extends JpaRepository<User, String> {
}