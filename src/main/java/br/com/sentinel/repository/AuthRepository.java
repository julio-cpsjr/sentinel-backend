package br.com.sentinel.repository;

import br.com.sentinel.model.AuthLogin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthRepository extends JpaRepository<AuthLogin, Long> {
    Optional<AuthLogin> findByEmail(String email);
}
