package org.smartstitch.controller;

import org.smartstitch.dto.UserDTORequest;
import org.smartstitch.dto.UserDTOResponse;
import org.smartstitch.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/user")
@Tag(name = "User API")
public class UserController {

    @Autowired
    UserService userService;


    @Operation(summary = "Add a new user", description = "Create a new user and returns a created object.")
    @ApiResponses(value = {@ApiResponse(responseCode = "201", description = "User Created"),
            @ApiResponse(responseCode = "400", description = "Invalid input")})
    @PostMapping("/add")
    @PreAuthorize("hasAnyRole('ADMIN', 'CUSTOMER')")
    public ResponseEntity<UserDTOResponse> addUser(@Valid @RequestBody UserDTORequest user) {
        UserDTOResponse response = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @Operation(summary = "Get a user by id", description = "Returns a user as per id")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Successfully retrieved"),
            @ApiResponse(responseCode = "404", description = "User not found")})
    @GetMapping("/get/{id}")
    @PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
    public UserDTOResponse getUser(@PathVariable("id") Long id) {

        return userService.getUser(id);
    }

    @Operation(summary = "Update user", description = "Update a user and returns a updated object.")
    @ApiResponses(value = {@ApiResponse(responseCode = "201", description = "User updated successfully."),
            @ApiResponse(responseCode = "400", description = "Invalid input")})
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserDTOResponse updateAdmin(@PathVariable("id") Long id, @RequestBody UserDTORequest user) {

        return userService.updateUser(id, user);
    }

    @Operation(summary = "Delete a user by id", description = "Delete a user as per id")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "User deleted successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")})
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUserById(@PathVariable("id") Long id) {

        userService.deleteUser(id);
    }
}

