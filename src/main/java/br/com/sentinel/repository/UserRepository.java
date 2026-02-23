package br.com.sentinel.repository;

import br.com.sentinel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {

}
