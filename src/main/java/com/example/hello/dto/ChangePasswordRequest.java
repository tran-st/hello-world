package com.example.hello.dto;

public record ChangePasswordRequest(String oldPassword, String newPassword) {
}
