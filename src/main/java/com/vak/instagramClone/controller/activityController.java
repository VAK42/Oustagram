package com.vak.instagramClone.controller;
import com.vak.instagramClone.model.notification;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.service.followService;
import com.vak.instagramClone.service.notificationService;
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
@RequestMapping("/activity")
public class activityController {
  private final userService userSvc;
  private final notificationService notifSvc;
  private final followService followSvc;
  public activityController(userService userSvc, notificationService notifSvc, followService followSvc) {
  this.userSvc = userSvc;
  this.notifSvc = notifSvc;
  this.followSvc = followSvc;
  }
  @GetMapping
  public String activity(@AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "0") int page,
            Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  notifSvc.markAllAsRead(currentUser);
  Page<notification> notifications = notifSvc.getNotifications(currentUser, page, 30);
  Map<Long, Boolean> followingMap = new HashMap<>();
  for (notification n : notifications.getContent()) {
    followingMap.put(n.getActor().getId(), followSvc.isFollowing(currentUser, n.getActor()));
  }
  model.addAttribute("currentUser", currentUser);
  model.addAttribute("notifications", notifications.getContent());
  model.addAttribute("followingMap", followingMap);
  model.addAttribute("hasNext", notifications.hasNext());
  model.addAttribute("currentPage", page);
  return "activity";
  }
}