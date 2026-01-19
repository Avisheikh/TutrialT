package com.tutorialt.user.dto;

import java.time.LocalDateTime;

/**
 * DTO for User entity
 */
public record UserDto(
    Long id,
    String username,
    String email,
    String firstName,
    String lastName,
    LocalDateTime createdAt
) {}
