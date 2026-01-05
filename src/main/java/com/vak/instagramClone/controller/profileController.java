package com.vak.instagramClone.controller;
import com.vak.instagramClone.model.highlight;
import com.vak.instagramClone.model.post;
import com.vak.instagramClone.model.story;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.service.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Controller
@RequestMapping("/profile")
public class profileController {
  private final userService userSvc;
  private final postService postSvc;
  private final followService followSvc;
  private final likeService likeSvc;
  private final savedPostService savedSvc;
  private final storyService storySvc;
  private final highlightService highlightSvc;
  public profileController(userService userSvc, postService postSvc, followService followSvc,
              likeService likeSvc, savedPostService savedSvc, storyService storySvc,
              highlightService highlightSvc) {
  this.userSvc = userSvc;
  this.postSvc = postSvc;
  this.followSvc = followSvc;
  this.likeSvc = likeSvc;
  this.savedSvc = savedSvc;
  this.storySvc = storySvc;
  this.highlightSvc = highlightSvc;
  }
  @GetMapping("/{username}")
  public String viewProfile(@PathVariable String username,
              @AuthenticationPrincipal UserDetails userDetails,
              Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  user profileUser = userSvc.findByUsername(username)
    .orElseThrow(() -> new RuntimeException("Profile Not Found"));
  List<post> posts = postSvc.findByUser(profileUser);
  List<highlight> highlights = highlightSvc.getHighlightsByUser(profileUser);
  List<story> activeStories = storySvc.getActiveStoriesByUser(profileUser);
  long postsCount = postSvc.countByUser(profileUser);
  long followersCount = followSvc.getFollowersCount(profileUser);
  long followingCount = followSvc.getFollowingCount(profileUser);
  boolean isFollowing = followSvc.isFollowing(currentUser, profileUser);
  boolean isOwnProfile = currentUser.getId().equals(profileUser.getId());
  Map<Long, Long> likeCounts = new HashMap<>();
  for (post p : posts) {
    likeCounts.put(p.getId(), likeSvc.getLikeCount(p));
  }
  model.addAttribute("currentUser", currentUser);
  model.addAttribute("profileUser", profileUser);
  model.addAttribute("posts", posts);
  model.addAttribute("highlights", highlights);
  model.addAttribute("hasActiveStory", !activeStories.isEmpty());
  model.addAttribute("postsCount", postsCount);
  model.addAttribute("followersCount", followersCount);
  model.addAttribute("followingCount", followingCount);
  model.addAttribute("isFollowing", isFollowing);
  model.addAttribute("isOwnProfile", isOwnProfile);
  model.addAttribute("likeCounts", likeCounts);
  return "profile";
  }
  @GetMapping("/edit")
  public String editProfilePage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  model.addAttribute("currentUser", currentUser);
  return "editProfile";
  }
  @PostMapping("/edit")
  public String updateProfile(@AuthenticationPrincipal UserDetails userDetails,
                @RequestParam String fullName,
                @RequestParam(required = false) String bio,
                @RequestParam(required = false) String website,
                @RequestParam(required = false) String profilePicture,
                RedirectAttributes redirectAttributes) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  userSvc.updateProfile(currentUser, fullName, bio, website, profilePicture);
  redirectAttributes.addFlashAttribute("message", "Profile Updated Successfully");
  return "redirect:/profile/" + currentUser.getUsername();
  }
  @GetMapping("/{username}/followers")
  public String viewFollowers(@PathVariable String username,
                @AuthenticationPrincipal UserDetails userDetails,
                Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  user profileUser = userSvc.findByUsername(username)
    .orElseThrow(() -> new RuntimeException("Profile Not Found"));
  List<user> followers = followSvc.getFollowers(profileUser);
  Map<Long, Boolean> followingMap = new HashMap<>();
  for (user u : followers) {
    followingMap.put(u.getId(), followSvc.isFollowing(currentUser, u));
  }
  model.addAttribute("currentUser", currentUser);
  model.addAttribute("profileUser", profileUser);
  model.addAttribute("users", followers);
  model.addAttribute("followingMap", followingMap);
  model.addAttribute("title", "Followers");
  return "userList";
  }
  @GetMapping("/{username}/following")
  public String viewFollowing(@PathVariable String username,
                @AuthenticationPrincipal UserDetails userDetails,
                Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  user profileUser = userSvc.findByUsername(username)
    .orElseThrow(() -> new RuntimeException("Profile Not Found"));
  List<user> following = followSvc.getFollowing(profileUser);
  Map<Long, Boolean> followingMap = new HashMap<>();
  for (user u : following) {
    followingMap.put(u.getId(), followSvc.isFollowing(currentUser, u));
  }
  model.addAttribute("currentUser", currentUser);
  model.addAttribute("profileUser", profileUser);
  model.addAttribute("users", following);
  model.addAttribute("followingMap", followingMap);
  model.addAttribute("title", "Following");
  return "userList";
  }
}