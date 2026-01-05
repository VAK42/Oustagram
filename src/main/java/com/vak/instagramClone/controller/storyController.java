package com.vak.instagramClone.controller;
import com.vak.instagramClone.model.story;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.service.storyService;
import com.vak.instagramClone.service.userService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;
@Controller
@RequestMapping("/story")
public class storyController {
  private final userService userSvc;
  private final storyService storySvc;
  public storyController(userService userSvc, storyService storySvc) {
  this.userSvc = userSvc;
  this.storySvc = storySvc;
  }
  @GetMapping("/new")
  public String createStoryPage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  model.addAttribute("currentUser", currentUser);
  return "createStory";
  }
  @PostMapping("/new")
  public String createStory(@AuthenticationPrincipal UserDetails userDetails,
              @RequestParam String imageUrl,
              RedirectAttributes redirectAttributes) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  storySvc.create(currentUser, imageUrl);
  redirectAttributes.addFlashAttribute("message", "Story Added Successfully");
  return "redirect:/";
  }
  @GetMapping("/view/{username}")
  public String viewStories(@PathVariable String username,
              @AuthenticationPrincipal UserDetails userDetails,
              Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  user storyUser = userSvc.findByUsername(username)
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  List<story> stories = storySvc.getActiveStoriesByUser(storyUser);
  List<user> allStoryUsers = storySvc.getUsersWithActiveStories(currentUser.getId());
  int currentIndex = 0;
  for (int i = 0; i < allStoryUsers.size(); i++) {
    if (allStoryUsers.get(i).getUsername().equals(username)) {
    currentIndex = i;
    break;
    }
  }
  String prevUser = currentIndex > 0 ? allStoryUsers.get(currentIndex - 1).getUsername() : null;
  String nextUser = currentIndex < allStoryUsers.size() - 1 ? allStoryUsers.get(currentIndex + 1).getUsername() : null;
  model.addAttribute("currentUser", currentUser);
  model.addAttribute("storyUser", storyUser);
  model.addAttribute("stories", stories);
  model.addAttribute("prevUser", prevUser);
  model.addAttribute("nextUser", nextUser);
  return "storyView";
  }
  @PostMapping("/{id}/delete")
  public String deleteStory(@PathVariable Long id,
              @AuthenticationPrincipal UserDetails userDetails,
              RedirectAttributes redirectAttributes) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  story targetStory = storySvc.findById(id)
    .orElseThrow(() -> new RuntimeException("Story Not Found"));
  if (!currentUser.getId().equals(targetStory.getUser().getId())) {
    return "redirect:/";
  }
  storySvc.delete(targetStory);
  redirectAttributes.addFlashAttribute("message", "Story Deleted Successfully");
  return "redirect:/profile/" + currentUser.getUsername();
  }
}