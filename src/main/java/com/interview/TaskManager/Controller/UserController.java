package com.interview.TaskManager.Controller;

import com.interview.TaskManager.Dtos.Request.CreateUserDto;
import com.interview.TaskManager.Dtos.Request.LoginUserDto;
import com.interview.TaskManager.Dtos.Response.LoginResponseDto;
import com.interview.TaskManager.Dtos.Response.UserResponseDto;
import com.interview.TaskManager.Interface.IUserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/users")
@AllArgsConstructor
public class UserController {

    private final IUserService userService;

    @PostMapping("/sign-up")
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody CreateUserDto request) {
        UserResponseDto response = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginUserDto request) {
        LoginResponseDto response = userService.login(request);
        return ResponseEntity.ok(response);
    }
}