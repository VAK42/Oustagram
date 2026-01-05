package com.vak.instagramClone.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "users")
public class user {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(unique = true, nullable = false)
  private String username;
  @Column(unique = true, nullable = false)
  private String email;
  @Column(nullable = false)
  private String password;
  private String fullName;
  @Column(length = 500)
  private String bio;
  private String profilePicture;
  private String website;
  private Boolean isPrivate = false;
  private Boolean isVerified = false;
  private LocalDateTime createdAt;
  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<post> posts = new ArrayList<>();
  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<story> stories = new ArrayList<>();
  @OneToMany(mappedBy = "follower", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<follow> following = new ArrayList<>();
  @OneToMany(mappedBy = "following", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<follow> followers = new ArrayList<>();
  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<like> likes = new ArrayList<>();
  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<savedPost> savedPosts = new ArrayList<>();
  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<notification> notifications = new ArrayList<>();
  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<highlight> highlights = new ArrayList<>();
  @PrePersist
  protected void onCreate() {
  createdAt = LocalDateTime.now();
  }
  public user() {}
  public user(String username, String email, String password, String fullName) {
  this.username = username;
  this.email = email;
  this.password = password;
  this.fullName = fullName;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getUsername() { return username; }
  public void setUsername(String username) { this.username = username; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
  public String getFullName() { return fullName; }
  public void setFullName(String fullName) { this.fullName = fullName; }
  public String getBio() { return bio; }
  public void setBio(String bio) { this.bio = bio; }
  public String getProfilePicture() { return profilePicture; }
  public void setProfilePicture(String profilePicture) { this.profilePicture = profilePicture; }
  public String getWebsite() { return website; }
  public void setWebsite(String website) { this.website = website; }
  public Boolean getIsPrivate() { return isPrivate; }
  public void setIsPrivate(Boolean isPrivate) { this.isPrivate = isPrivate; }
  public Boolean getIsVerified() { return isVerified; }
  public void setIsVerified(Boolean isVerified) { this.isVerified = isVerified; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
  public List<post> getPosts() { return posts; }
  public void setPosts(List<post> posts) { this.posts = posts; }
  public List<story> getStories() { return stories; }
  public void setStories(List<story> stories) { this.stories = stories; }
  public List<follow> getFollowing() { return following; }
  public void setFollowing(List<follow> following) { this.following = following; }
  public List<follow> getFollowers() { return followers; }
  public void setFollowers(List<follow> followers) { this.followers = followers; }
  public List<like> getLikes() { return likes; }
  public void setLikes(List<like> likes) { this.likes = likes; }
  public List<savedPost> getSavedPosts() { return savedPosts; }
  public void setSavedPosts(List<savedPost> savedPosts) { this.savedPosts = savedPosts; }
  public List<notification> getNotifications() { return notifications; }
  public void setNotifications(List<notification> notifications) { this.notifications = notifications; }
  public List<highlight> getHighlights() { return highlights; }
  public void setHighlights(List<highlight> highlights) { this.highlights = highlights; }
}