package br.com.sentinel.service;


import br.com.sentinel.model.User;
import br.com.sentinel.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User save(User user) {
        return userRepository.save(user);
    }
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow();
    }
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
    public User update(Long id, User user) {
        user.setId(id);
        user.setName(user.getName());
        user.setEmail(user.getEmail());
        user.setEnterprise(user.getEnterprise());
        return userRepository.save(user);
    }
}
