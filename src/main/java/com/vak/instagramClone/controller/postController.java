package com.vak.instagramClone.controller;
import com.vak.instagramClone.model.post;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.service.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Optional;
@Controller
@RequestMapping("/post")
public class postController {
  private final userService userSvc;
  private final postService postSvc;
  private final likeService likeSvc;
  private final savedPostService savedSvc;
  public postController(userService userSvc, postService postSvc, likeService likeSvc, savedPostService savedSvc) {
  this.userSvc = userSvc;
  this.postSvc = postSvc;
  this.likeSvc = likeSvc;
  this.savedSvc = savedSvc;
  }
  @GetMapping("/new")
  public String createPostPage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  model.addAttribute("currentUser", currentUser);
  return "createPost";
  }
  @PostMapping("/new")
  public String createPost(@AuthenticationPrincipal UserDetails userDetails,
              @RequestParam String imageUrl,
              @RequestParam(required = false) String caption,
              @RequestParam(required = false) String location,
              RedirectAttributes redirectAttributes) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  postSvc.create(currentUser, imageUrl, caption, location);
  redirectAttributes.addFlashAttribute("message", "Post Created Successfully");
  return "redirect:/";
  }
  @GetMapping("/{id}")
  public String viewPost(@PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails,
            Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  post targetPost = postSvc.findById(id)
    .orElseThrow(() -> new RuntimeException("Post Not Found"));
  boolean isLiked = likeSvc.isLikedByUser(currentUser, targetPost);
  boolean isSaved = savedSvc.isSavedByUser(currentUser, targetPost);
  long likeCount = likeSvc.getLikeCount(targetPost);
  boolean isOwner = currentUser.getId().equals(targetPost.getUser().getId());
  model.addAttribute("currentUser", currentUser);
  model.addAttribute("post", targetPost);
  model.addAttribute("isLiked", isLiked);
  model.addAttribute("isSaved", isSaved);
  model.addAttribute("likeCount", likeCount);
  model.addAttribute("isOwner", isOwner);
  return "postDetail";
  }
  @GetMapping("/{id}/edit")
  public String editPostPage(@PathVariable Long id,
              @AuthenticationPrincipal UserDetails userDetails,
              Model model) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  post targetPost = postSvc.findById(id)
    .orElseThrow(() -> new RuntimeException("Post Not Found"));
  if (!currentUser.getId().equals(targetPost.getUser().getId())) {
    return "redirect:/";
  }
  model.addAttribute("currentUser", currentUser);
  model.addAttribute("post", targetPost);
  return "editPost";
  }
  @PostMapping("/{id}/edit")
  public String updatePost(@PathVariable Long id,
              @AuthenticationPrincipal UserDetails userDetails,
              @RequestParam(required = false) String caption,
              @RequestParam(required = false) String location,
              RedirectAttributes redirectAttributes) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  post targetPost = postSvc.findById(id)
    .orElseThrow(() -> new RuntimeException("Post Not Found"));
  if (!currentUser.getId().equals(targetPost.getUser().getId())) {
    return "redirect:/";
  }
  postSvc.update(targetPost, caption, location);
  redirectAttributes.addFlashAttribute("message", "Post Updated Successfully");
  return "redirect:/post/" + id;
  }
  @PostMapping("/{id}/delete")
  public String deletePost(@PathVariable Long id,
              @AuthenticationPrincipal UserDetails userDetails,
              RedirectAttributes redirectAttributes) {
  user currentUser = userSvc.findByUsername(userDetails.getUsername())
    .orElseThrow(() -> new RuntimeException("User Not Found"));
  post targetPost = postSvc.findById(id)
    .orElseThrow(() -> new RuntimeException("Post Not Found"));
  if (!currentUser.getId().equals(targetPost.getUser().getId())) {
    return "redirect:/";
  }
  postSvc.delete(targetPost);
  redirectAttributes.addFlashAttribute("message", "Post Deleted Successfully");
  return "redirect:/profile/" + currentUser.getUsername();
  }
}