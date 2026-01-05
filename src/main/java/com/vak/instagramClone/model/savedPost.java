package com.vak.instagramClone.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "savedPosts", uniqueConstraints = @UniqueConstraint(columnNames = {"userId", "postId"}))
public class savedPost {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "userId", nullable = false)
  private user user;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "postId", nullable = false)
  private post post;
  private LocalDateTime createdAt;
  @PrePersist
  protected void onCreate() {
  createdAt = LocalDateTime.now();
  }
  public savedPost() {}
  public savedPost(user user, post post) {
  this.user = user;
  this.post = post;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public user getUser() { return user; }
  public void setUser(user user) { this.user = user; }
  public post getPost() { return post; }
  public void setPost(post post) { this.post = post; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}