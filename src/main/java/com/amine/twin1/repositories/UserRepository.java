package com.amine.twin1.repositories;

import com.amine.twin1.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByCin(Long cin);
}
