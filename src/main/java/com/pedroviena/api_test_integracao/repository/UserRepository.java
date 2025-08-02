package com.pedroviena.api_test_integracao.repository;

import com.pedroviena.api_test_integracao.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
