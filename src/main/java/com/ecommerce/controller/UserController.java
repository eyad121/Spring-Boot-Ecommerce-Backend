package com.ecommerce.controller;

import com.ecommerce.dto.UserCreateDTO;
import com.ecommerce.dto.UserResponseDTO;
import com.ecommerce.dto.UserUpdateDTO;
import com.ecommerce.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
private final UserService userService;

public UserController(UserService userService) {  // Constructor injection
    this.userService = userService;
}
// GET ALL USERS
@GetMapping
public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
    return ResponseEntity.ok(userService.getAllUsers());
    // Equivalent to: return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
}
// GET USER BY ID
@GetMapping("/{id}")
public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
    return ResponseEntity.ok(userService.getUserById(id));
}
// GET USER BY EMAIL
@GetMapping("/email/{email}")
public ResponseEntity<UserResponseDTO> getUserByEmail(@PathVariable String email) {
    return ResponseEntity.ok(userService.getUserByEmail(email));
}
// CREATE USER
@PostMapping
public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserCreateDTO userDTO) {
    UserResponseDTO createdUser = userService.createUser(userDTO);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
}
// UPDATE USER
@PutMapping("/{id}")
public ResponseEntity<UserResponseDTO> updateUser(
        @PathVariable Long id,
        @Valid @RequestBody UserUpdateDTO userDTO) {
    return ResponseEntity.ok(userService.updateUser(id, userDTO));
}
// DELETE USER
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
    userService.deleteUser(id);
    return ResponseEntity.noContent().build();
}}
