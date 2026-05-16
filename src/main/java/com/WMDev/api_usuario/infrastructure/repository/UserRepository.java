package com.WMDev.api_usuario.infrastructure.repository;

import com.WMDev.api_usuario.infrastructure.entities.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
    boolean existsByEmail(String email);
}
