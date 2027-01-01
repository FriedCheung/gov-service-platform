package dev.friedcheung.govservice.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {
  @Mock AppUserMapper users;
  @Mock PasswordEncoder passwordEncoder;
  @Mock AuthenticationManager authenticationManager;
  @Mock JwtService jwtService;

  private AuthController controller;

  @BeforeEach
  void setUp() {
    controller = new AuthController(users, passwordEncoder, authenticationManager, jwtService);
  }

  @Test
  void registrationAlwaysCreatesApplicantAndReturnsToken() {
    when(users.findByUsername("alice")).thenReturn(null);
    when(passwordEncoder.encode("StrongPass123")).thenReturn("bcrypt-hash");
    when(jwtService.generateToken("alice", "APPLICANT")).thenReturn("signed-token");

    var response = controller.register(
      new AuthController.RegisterRequest("alice", "StrongPass123", "Alice"));

    assertEquals("signed-token", response.accessToken());
    assertEquals("Bearer", response.tokenType());
    assertEquals("APPLICANT", response.role());
    verify(users).insert(argThat(user ->
      user.username().equals("alice")
        && user.passwordHash().equals("bcrypt-hash")
        && user.role().equals("APPLICANT")));
    verify(jwtService).generateToken("alice", "APPLICANT");
  }

  @Test
  void registrationRejectsDuplicateUsername() {
    when(users.findByUsername("alice"))
      .thenReturn(new AppUser(1L, "alice", "hash", "Alice", "APPLICANT", null));

    ResponseStatusException exception = assertThrows(ResponseStatusException.class,
      () -> controller.register(new AuthController.RegisterRequest(
        "alice", "StrongPass123", "Alice")));

    assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
    verify(users, never()).insert(any());
    verify(passwordEncoder, never()).encode(anyString());
  }
}
