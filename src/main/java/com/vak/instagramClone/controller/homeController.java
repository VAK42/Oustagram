package com.vak.instagramClone.controller;
import com.vak.instagramClone.model.post;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.service.*;
import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Controller
public class homeController {
  private final userService userSvc;
  private final postService postSvc;
  private final storyService storySvc;
  private final likeService likeSvc;
  private final savedPostService savedSvc;
  private final followService followSvc;
  private final notificationService notifSvc;
  public homeController(userService userSvc, postService postSvc, storyService storySvc,
            likeService likeSvc, savedPostService savedSvc, followService followSvc,
            notificationService notifSvc) {
  this.userSvc = userSvc;
  this.postSvc = postSvc;
  this.storySvc = storySvc;
  this.likeSvc = likeSvc;
  this.savedSvc = savedSvc;
  this.followSvc = followSvc;
  this.notifSvc = notifSvc;
  }
  @GetMapping("/")
  public String home(@AuthenticationPrincipal UserDetails userDetails,
          @RequestParam(defaultValue = "0") int page,
          Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  Page<post> feedPosts = postSvc.getFeed(currentUser.getId(), page, 10);
  List<user> storiesUsers = storySvc.getUsersWithActiveStories(currentUser.getId());
  List<user> suggestions = userSvc.getSuggestedUsers(currentUser.getId());
  Map<Long, Boolean> likedMap = new HashMap<>();
  Map<Long, Boolean> savedMap = new HashMap<>();
  Map<Long, Long> likeCounts = new HashMap<>();
  for (post p : feedPosts.getContent()) {
    likedMap.put(p.getId(), likeSvc.isLikedByUser(currentUser, p));
    savedMap.put(p.getId(), savedSvc.isSavedByUser(currentUser, p));
    likeCounts.put(p.getId(), likeSvc.getLikeCount(p));
  }
  model.addAttribute("currentUser", currentUser);
  model.addAttribute("posts", feedPosts.getContent());
  model.addAttribute("storiesUsers", storiesUsers);
  model.addAttribute("suggestions", suggestions);
  model.addAttribute("likedMap", likedMap);
  model.addAttribute("savedMap", savedMap);
  model.addAttribute("likeCounts", likeCounts);
  model.addAttribute("hasNext", feedPosts.hasNext());
  model.addAttribute("currentPage", page);
  model.addAttribute("unreadNotifications", notifSvc.getUnreadCount(currentUser));
  model.addAttribute("hasActiveStory", storySvc.hasActiveStory(currentUser));
  return "home";
  }
}