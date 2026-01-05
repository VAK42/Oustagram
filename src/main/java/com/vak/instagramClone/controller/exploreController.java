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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.HashMap;
import java.util.Map;
@Controller
@RequestMapping("/explore")
public class exploreController {
  private final userService userSvc;
  private final postService postSvc;
  private final likeService likeSvc;
  public exploreController(userService userSvc, postService postSvc, likeService likeSvc) {
  this.userSvc = userSvc;
  this.postSvc = postSvc;
  this.likeSvc = likeSvc;
  }
  @GetMapping
  public String explore(@AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "0") int page,
            Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  Page<post> explorePosts = postSvc.getRandomPosts(currentUser.getId(), page, 24);
  Map<Long, Long> likeCounts = new HashMap<>();
  for (post p : explorePosts.getContent()) {
    likeCounts.put(p.getId(), likeSvc.getLikeCount(p));
  }
  model.addAttribute("currentUser", currentUser);
  model.addAttribute("posts", explorePosts.getContent());
  model.addAttribute("likeCounts", likeCounts);
  model.addAttribute("hasNext", explorePosts.hasNext());
  model.addAttribute("currentPage", page);
  return "explore";
  }
}