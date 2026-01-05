package com.vak.instagramClone.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "follows", uniqueConstraints = @UniqueConstraint(columnNames = {"followerId", "followingId"}))
public class follow {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "followerId", nullable = false)
  private user follower;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "followingId", nullable = false)
  private user following;
  private LocalDateTime createdAt;
  @PrePersist
  protected void onCreate() {
  createdAt = LocalDateTime.now();
  }
  public follow() {}
  public follow(user follower, user following) {
  this.follower = follower;
  this.following = following;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public user getFollower() { return follower; }
  public void setFollower(user follower) { this.follower = follower; }
  public user getFollowing() { return following; }
  public void setFollowing(user following) { this.following = following; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}