package com.example.hello.controller;
import com.example.hello.dto.LoginResponse;
import com.example.hello.dto.UserDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.example.hello.service.UserService;

@RestController
public class HelloController {
    private final UserService userService;

    public HelloController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("hello")
    public String sayHello() {
        return "Hello, world!";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/greet")
    public ResponseEntity<String> greet(@RequestParam(defaultValue = "enemy") String name, Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok("Hello " + name + ", from " + username + "!");
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody UserDTO userDTO) {
        return userService.login(userDTO.username(), userDTO.password());
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String message = userService.logout(token);
        return ResponseEntity.ok(message);
    }

    @GetMapping("/me")
    public ResponseEntity<String> me(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        return ResponseEntity.ok(userService.me(token));
    }
}
