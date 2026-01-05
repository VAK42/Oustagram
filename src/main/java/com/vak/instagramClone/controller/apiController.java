package com.vak.instagramClone.controller;
import com.vak.instagramClone.model.post;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/api")
public class apiController {
  private final userService userSvc;
  private final postService postSvc;
  private final likeService likeSvc;
  private final followService followSvc;
  private final savedPostService savedSvc;
  public apiController(userService userSvc, postService postSvc, likeService likeSvc,
            followService followSvc, savedPostService savedSvc) {
  this.userSvc = userSvc;
  this.postSvc = postSvc;
  this.likeSvc = likeSvc;
  this.followSvc = followSvc;
  this.savedSvc = savedSvc;
  }
  @PostMapping("/like/{postId}")
  public ResponseEntity<Map<String, Object>> toggleLike(@PathVariable Long postId,
                            @AuthenticationPrincipal UserDetails userDetails) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  post targetPost = postSvc.findById(postId)
    .orElseThrow(() -> new RuntimeException("Post Not Found"));
  boolean liked = likeSvc.toggleLike(currentUser, targetPost);
  long count = likeSvc.getLikeCount(targetPost);
  Map<String, Object> response = new HashMap<>();
  response.put("liked", liked);
  response.put("count", count);
  return ResponseEntity.ok(response);
  }
  @PostMapping("/follow/{userId}")
  public ResponseEntity<Map<String, Object>> toggleFollow(@PathVariable Long userId,
                              @AuthenticationPrincipal UserDetails userDetails) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  user targetUser = userSvc.findById(userId)
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  boolean following = followSvc.toggleFollow(currentUser, targetUser);
  long followersCount = followSvc.getFollowersCount(targetUser);
  Map<String, Object> response = new HashMap<>();
  response.put("following", following);
  response.put("followersCount", followersCount);
  return ResponseEntity.ok(response);
  }
  @PostMapping("/save/{postId}")
  public ResponseEntity<Map<String, Object>> toggleSave(@PathVariable Long postId,
                            @AuthenticationPrincipal UserDetails userDetails) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  post targetPost = postSvc.findById(postId)
    .orElseThrow(() -> new RuntimeException("Post Not Found"));
  boolean saved = savedSvc.toggleSave(currentUser, targetPost);
  Map<String, Object> response = new HashMap<>();
  response.put("saved", saved);
  return ResponseEntity.ok(response);
  }
}