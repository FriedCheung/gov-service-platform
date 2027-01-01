package dev.friedcheung.govservice.security;

import java.time.LocalDateTime;

public record AppUser(Long id, String username, String passwordHash, String displayName,
                      String role, LocalDateTime createdAt) {}
