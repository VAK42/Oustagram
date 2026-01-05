package com.vak.instagramClone.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "highlights")
public class highlight {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "userId", nullable = false)
  private user user;
  @Column(nullable = false)
  private String title;
  private String coverImage;
  private LocalDateTime createdAt;
  @OneToMany(mappedBy = "highlight", cascade = CascadeType.ALL)
  private List<story> stories = new ArrayList<>();
  @PrePersist
  protected void onCreate() {
  createdAt = LocalDateTime.now();
  }
  public highlight() {}
  public highlight(user user, String title) {
  this.user = user;
  this.title = title;
  }
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public user getUser() { return user; }
  public void setUser(user user) { this.user = user; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getCoverImage() { return coverImage; }
  public void setCoverImage(String coverImage) { this.coverImage = coverImage; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
  public List<story> getStories() { return stories; }
  public void setStories(List<story> stories) { this.stories = stories; }
}