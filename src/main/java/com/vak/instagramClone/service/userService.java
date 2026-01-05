package com.vak.instagramClone.service;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.repository.userRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class userService {
  private final userRepository userRepo;
  private final PasswordEncoder passwordEncoder;
  public userService(userRepository userRepo, PasswordEncoder passwordEncoder) {
  this.userRepo = userRepo;
  this.passwordEncoder = passwordEncoder;
  }
  public user register(String username, String email, String password, String fullName) {
  if (userRepo.existsByUsername(username)) {
    throw new RuntimeException("Username Already Exists");
  }
  if (userRepo.existsByEmail(email)) {
    throw new RuntimeException("Email Already Exists");
  }
  user newUser = new user(username, email, passwordEncoder.encode(password), fullName);
  newUser.setProfilePicture("https://images.unsplash.com/photo-1511367461989-f85a21fda167?w=150&h=150&fit=crop");
  return userRepo.save(newUser);
  }
  public Optional<user> findByUsername(String username) {
  return userRepo.findByUsername(username);
  }
  public Optional<user> findById(Long id) {
  return userRepo.findById(id);
  }
  public List<user> searchUsers(String query) {
  return userRepo.searchUsers(query);
  }
  public List<user> getSuggestedUsers(Long userId) {
  List<user> suggestions = userRepo.findSuggestedUsers(userId);
  return suggestions.size() > 5 ? suggestions.subList(0, 5) : suggestions;
  }
  public user updateProfile(user currentUser, String fullName, String bio, String website, String profilePicture) {
  currentUser.setFullName(fullName);
  currentUser.setBio(bio);
  currentUser.setWebsite(website);
  if (profilePicture != null && !profilePicture.isEmpty()) {
    currentUser.setProfilePicture(profilePicture);
  }
  return userRepo.save(currentUser);
  }
  public user save(user u) {
  return userRepo.save(u);
  }
  public List<user> findAll() {
  return userRepo.findAll();
  }
}