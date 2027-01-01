package dev.friedcheung.govservice.security;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
  private final AppUserMapper users;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authenticationManager;
  private final JwtService jwtService;

  public AuthController(AppUserMapper users, PasswordEncoder passwordEncoder,
                        AuthenticationManager authenticationManager, JwtService jwtService) {
    this.users = users; this.passwordEncoder = passwordEncoder;
    this.authenticationManager = authenticationManager; this.jwtService = jwtService;
  }

  @PostMapping("/register")
  @ResponseStatus(HttpStatus.CREATED)
  public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
    if (users.findByUsername(request.username()) != null) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
    }
    AppUser user = new AppUser(null, request.username(), passwordEncoder.encode(request.password()),
      request.displayName(), "APPLICANT", null);
    users.insert(user);
    return new AuthResponse(jwtService.generateToken(request.username(), "APPLICANT"),
      request.username(), request.displayName(), "APPLICANT");
  }

  @PostMapping("/login")
  public AuthResponse login(@Valid @RequestBody LoginRequest request) {
    Authentication authentication = authenticationManager.authenticate(
      new UsernamePasswordAuthenticationToken(request.username(), request.password()));
    var principal = (org.springframework.security.core.userdetails.UserDetails) authentication.getPrincipal();
    String role = principal.getAuthorities().iterator().next().getAuthority().replace("ROLE_", "");
    AppUser user = users.findByUsername(request.username());
    return new AuthResponse(jwtService.generateToken(user.username(), role),
      user.username(), user.displayName(), role);
  }

  public record RegisterRequest(@NotBlank @Size(min=3, max=50) String username,
                                @NotBlank @Size(min=8, max=72) String password,
                                @NotBlank @Size(max=80) String displayName) {}
  public record LoginRequest(@NotBlank String username, @NotBlank String password) {}
  public record AuthResponse(String accessToken, String tokenType, String username,
                             String displayName, String role) {
    public AuthResponse(String accessToken, String username, String displayName, String role) {
      this(accessToken, "Bearer", username, displayName, role);
    }
  }
}
