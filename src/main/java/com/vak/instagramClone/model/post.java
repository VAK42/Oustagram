package com.vak.instagramClone.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "posts")
public class post {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "userId", nullable = false)
  private user user;
  @Column(nullable = false)
  private String imageUrl;
  @Column(length = 2200)
  private String caption;
  private String location;
  private LocalDateTime createdAt;
  @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<like> likes = new ArrayList<>();
  @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<savedPost> savedBy = new ArrayList<>();
  @PrePersist
  protected void onCreate() {
  createdAt = LocalDateTime.now();
  }
  public post() {}
  public post(user user, String imageUrl, String caption) {
  this.user = user;
  this.imageUrl = imageUrl;
  this.caption = caption;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public user getUser() { return user; }
  public void setUser(user user) { this.user = user; }
  public String getImageUrl() { return imageUrl; }
  public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
  public String getCaption() { return caption; }
  public void setCaption(String caption) { this.caption = caption; }
  public String getLocation() { return location; }
  public void setLocation(String location) { this.location = location; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
  public List<like> getLikes() { return likes; }
  public void setLikes(List<like> likes) { this.likes = likes; }
  public List<savedPost> getSavedBy() { return savedBy; }
  public void setSavedBy(List<savedPost> savedBy) { this.savedBy = savedBy; }
}