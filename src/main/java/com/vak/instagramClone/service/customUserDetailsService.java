package com.vak.instagramClone.service;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.repository.userRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections;
@Service
public class customUserDetailsService implements UserDetailsService {
  private final userRepository userRepo;
  public customUserDetailsService(userRepository userRepo) {
  this.userRepo = userRepo;
  }
  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
  user foundUser = userRepo.findByUsername(username)
    .orElseThrow(() -> new UsernameNotFoundException("User Not Found: " + username));
  return new User(
    foundUser.getUsername(),
    foundUser.getPassword(),
    Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
  );
  }
}