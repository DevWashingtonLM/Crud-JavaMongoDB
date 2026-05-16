package com.WMDev.api_usuario.business;

import com.WMDev.api_usuario.infrastructure.entities.User;
import com.WMDev.api_usuario.infrastructure.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User saveUser(User user){
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        return userRepository.save(user);
    }
    public List<User> findUsers(){
        return userRepository.findAll();
    }

    public User updateUsers(User user){
        Optional<User> userAlready = userRepository.findById(user.getId());
        if(userAlready.isPresent()){
            return userRepository.save(user);
        }
        return new User();
    }
    public void deleteUser(String id){
        userRepository.deleteById(id);
    }
}
