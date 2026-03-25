package org.example.ps44700_ltqv_lab3.dao;

import org.example.ps44700_ltqv_lab3.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleDAO extends JpaRepository<UserRole, Long> {
}