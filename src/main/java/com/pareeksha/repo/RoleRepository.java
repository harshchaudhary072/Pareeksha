package com.pareeksha.repo;

import com.pareeksha.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long > {
}
