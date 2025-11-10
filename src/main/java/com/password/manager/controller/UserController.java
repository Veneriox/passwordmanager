package com.password.manager.controller;

import com.password.manager.dto.UserDto;
import com.password.manager.model.LoginRequest;
import com.password.manager.model.UserModel;
import com.password.manager.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public UserModel getUserById(@PathVariable Long id){
        return userService.getById(id);
    }

    @GetMapping("/all")
    public List<UserModel> getAllUswers(){
        return userService.getAllUsers();
    }

    @PostMapping("/")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto user){
        UserModel userModel = userService.createUser(user.mapToEntity());
        UserDto updatedDto = new UserDto(userModel);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody UserDto updatedUser){
        UserModel user = userService.updateUser(id, updatedUser.mapToEntity());
        UserDto updatedDto = new UserDto(user);
        return ResponseEntity.ok(updatedDto);
    }

    @PostMapping("/userLogin")
    public ResponseEntity<UserDto> login(@RequestBody LoginRequest loginRequest){
        UserModel user = userService.loginRequest(loginRequest);
        UserDto newUserDto = new UserDto(user);
        return ResponseEntity.ok(newUserDto);
    }
}
