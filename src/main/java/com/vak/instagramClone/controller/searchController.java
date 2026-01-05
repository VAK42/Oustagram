package com.vak.instagramClone.controller;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.service.followService;
import com.vak.instagramClone.service.userService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Controller
@RequestMapping("/search")
public class searchController {
  private final userService userSvc;
  private final followService followSvc;
  public searchController(userService userSvc, followService followSvc) {
  this.userSvc = userSvc;
  this.followSvc = followSvc;
  }
  @GetMapping
  public String search(@RequestParam(required = false) String q,
            @AuthenticationPrincipal UserDetails userDetails,
            Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  List<user> results = null;
  Map<Long, Boolean> followingMap = new HashMap<>();
  if (q != null && !q.trim().isEmpty()) {
    results = userSvc.searchUsers(q.trim());
    for (user u : results) {
    followingMap.put(u.getId(), followSvc.isFollowing(currentUser, u));
    }
  }
  model.addAttribute("currentUser", currentUser);
  model.addAttribute("query", q);
  model.addAttribute("results", results);
  model.addAttribute("followingMap", followingMap);
  return "search";
  }
}