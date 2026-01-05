package com.vak.instagramClone.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "notifications")
public class notification {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "userId", nullable = false)
  private user user;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "actorId", nullable = false)
  private user actor;
  @Column(nullable = false)
  private String type;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "postId")
  private post post;
  private Boolean isRead = false;
  private LocalDateTime createdAt;
  @PrePersist
  protected void onCreate() {
  createdAt = LocalDateTime.now();
  }
  public notification() {}
  public notification(user user, user actor, String type) {
  this.user = user;
  this.actor = actor;
  this.type = type;
  }
  public notification(user user, user actor, String type, post post) {
  this.user = user;
  this.actor = actor;
  this.type = type;
  this.post = post;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public user getUser() { return user; }
  public void setUser(user user) { this.user = user; }
  public user getActor() { return actor; }
  public void setActor(user actor) { this.actor = actor; }
  public String getType() { return type; }
  public void setType(String type) { this.type = type; }
  public post getPost() { return post; }
  public void setPost(post post) { this.post = post; }
  public Boolean getIsRead() { return isRead; }
  public void setIsRead(Boolean isRead) { this.isRead = isRead; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}