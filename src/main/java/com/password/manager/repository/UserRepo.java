package com.password.manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.password.manager.model.UserModel;
import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<UserModel, Long> {
    Optional<UserModel> getByUsername(String username);
}
