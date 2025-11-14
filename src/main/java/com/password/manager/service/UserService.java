package com.password.manager.service;

import com.password.manager.model.LoginRequest;
import com.password.manager.model.VaultModel;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;
import com.password.manager.repository.UserRepo;
import com.password.manager.model.UserModel;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

@AllArgsConstructor
@Service
public class UserService {
    @Autowired
    private PasswordEncoder passwordEncoder;
    private final UserRepo userRepo;
    private final VaultService vaultService;

    public UserModel getById(Long id){
        return userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public List<UserModel> getAllUsers(){
        return userRepo.findAll();
    }

    public UserModel createUser(UserModel user){
        user.setPassword(user.getPassword());

        return userRepo.save(user);
    }

    @Transactional
    public void deleteUser(Long id){
        userRepo.deleteById((id));
    }

    public UserModel updateUser(Long id, UserModel updatedUser){
        UserModel existingUser = userRepo.getById(id);

        existingUser.setUsername(updatedUser.getUsername());
        existingUser.setMail(updatedUser.getMail());
        existingUser.setPassword(updatedUser.getPassword());
        existingUser.setVaults(updatedUser.getVaults());

        List<VaultModel> vaultIds = existingUser.getVaults();
        List<VaultModel> vaults = new ArrayList<>();
        for(VaultModel vaultModel : vaultIds){
            vaults.add(vaultService.getById(vaultModel.getId()));
        }
        existingUser.setVaults(vaults);

        return userRepo.save(existingUser);
    }

    public UserModel loginRequest(LoginRequest loginRequest){
        UserModel userModel = userRepo.getByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        if(userModel.getPassword().equals(loginRequest.getPassword())){
            return userModel;
        } else {
            throw new BadCredentialsException("Invalid username or password");
        }
    }
}
