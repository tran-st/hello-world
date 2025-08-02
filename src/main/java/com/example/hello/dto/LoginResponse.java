package com.example.hello.dto;
public record LoginResponse(String message, boolean success, int attempts, String token) {
}