package com.vak.instagramClone.controller;
import com.vak.instagramClone.model.savedPost;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.service.likeService;
import com.vak.instagramClone.service.savedPostService;
import com.vak.instagramClone.service.userService;
import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.HashMap;
import java.util.Map;
@Controller
@RequestMapping("/saved")
public class savedController {
  private final userService userSvc;
  private final savedPostService savedSvc;
  private final likeService likeSvc;
  public savedController(userService userSvc, savedPostService savedSvc, likeService likeSvc) {
  this.userSvc = userSvc;
  this.savedSvc = savedSvc;
  this.likeSvc = likeSvc;
  }
  @GetMapping
  public String savedPosts(@AuthenticationPrincipal UserDetails userDetails,
              @RequestParam(defaultValue = "0") int page,
              Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  Page<savedPost> saved = savedSvc.getSavedPosts(currentUser, page, 24);
  Map<Long, Long> likeCounts = new HashMap<>();
  for (savedPost sp : saved.getContent()) {
    likeCounts.put(sp.getPost().getId(), likeSvc.getLikeCount(sp.getPost()));
  }
  model.addAttribute("currentUser", currentUser);
  model.addAttribute("savedPosts", saved.getContent());
  model.addAttribute("likeCounts", likeCounts);
  model.addAttribute("hasNext", saved.hasNext());
  model.addAttribute("currentPage", page);
  return "saved";
  }
}