package dev.friedcheung.govservice.security;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class AppUserDetailsService implements UserDetailsService {
  private final AppUserMapper mapper;
  public AppUserDetailsService(AppUserMapper mapper) { this.mapper = mapper; }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    AppUser user = mapper.findByUsername(username);
    if (user == null) throw new UsernameNotFoundException("User not found");
    return User.withUsername(user.username()).password(user.passwordHash())
      .roles(user.role()).build();
  }
}
