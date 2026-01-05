package com.vak.instagramClone.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "stories")
public class story {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "userId", nullable = false)
  private user user;
  @Column(nullable = false)
  private String imageUrl;
  private LocalDateTime createdAt;
  private LocalDateTime expiresAt;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "highlightId")
  private highlight highlight;
  @PrePersist
  protected void onCreate() {
  createdAt = LocalDateTime.now();
  expiresAt = createdAt.plusHours(24);
  }
  public story() {}
  public story(user user, String imageUrl) {
  this.user = user;
  this.imageUrl = imageUrl;
  }
  public boolean isActive() {
  return LocalDateTime.now().isBefore(expiresAt);
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public user getUser() { return user; }
  public void setUser(user user) { this.user = user; }
  public String getImageUrl() { return imageUrl; }
  public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
  public LocalDateTime getExpiresAt() { return expiresAt; }
  public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }
  public highlight getHighlight() { return highlight; }
  public void setHighlight(highlight highlight) { this.highlight = highlight; }
}