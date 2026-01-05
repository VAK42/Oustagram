package com.vak.instagramClone.controller;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.service.userService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
@RequestMapping("/settings")
public class settingsController {
  private final userService userSvc;
  public settingsController(userService userSvc) {
  this.userSvc = userSvc;
  }
  @GetMapping
  public String settings(@AuthenticationPrincipal UserDetails userDetails, Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  model.addAttribute("currentUser", currentUser);
  return "settings";
  }
}