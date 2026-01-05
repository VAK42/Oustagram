package com.vak.instagramClone.controller;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.service.userService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class authController {
  private final userService userSvc;
  public authController(userService userSvc) {
  this.userSvc = userSvc;
  }
  @GetMapping("/login")
  public String loginPage(@RequestParam(required = false) String error,
              @RequestParam(required = false) String logout,
              Model model) {
  if (error != null) {
    model.addAttribute("error", "Invalid Username Or Password");
  }
  if (logout != null) {
    model.addAttribute("message", "You Have Been Logged Out Successfully");
  }
  return "login";
  }
  @GetMapping("/register")
  public String registerPage(Model model) {
  model.addAttribute("registerForm", new RegisterForm());
  return "register";
  }
  @PostMapping("/register")
  public String register(@Valid @ModelAttribute("registerForm") RegisterForm form,
            BindingResult result,
            RedirectAttributes redirectAttributes) {
  if (result.hasErrors()) {
    return "register";
  }
  if (!form.password.equals(form.confirmPassword)) {
    result.rejectValue("confirmPassword", "error.registerForm", "Passwords Do Not Match");
    return "register";
  }
  try {
    userSvc.register(form.username, form.email, form.password, form.fullName);
    redirectAttributes.addFlashAttribute("message", "Registration Successful! Please Log In");
    return "redirect:/login";
  } catch (RuntimeException e) {
    result.rejectValue("username", "error.registerForm", e.getMessage());
    return "register";
  }
  }
  public static class RegisterForm {
  @jakarta.validation.constraints.NotBlank(message = "Username Is Required")
  @jakarta.validation.constraints.Size(min = 3, max = 30, message = "Username Must Be 3-30 Characters")
  public String username;
  @jakarta.validation.constraints.NotBlank(message = "Email Is Required")
  @jakarta.validation.constraints.Email(message = "Invalid Email Format")
  public String email;
  @jakarta.validation.constraints.NotBlank(message = "Full Name Is Required")
  public String fullName;
  @jakarta.validation.constraints.NotBlank(message = "Password Is Required")
  @jakarta.validation.constraints.Size(min = 6, message = "Password Must Be At Least 6 Characters")
  public String password;
  @jakarta.validation.constraints.NotBlank(message = "Please Confirm Password")
  public String confirmPassword;
  public String getUsername() { return username; }
  public void setUsername(String username) { this.username = username; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getFullName() { return fullName; }
  public void setFullName(String fullName) { this.fullName = fullName; }
  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
  public String getConfirmPassword() { return confirmPassword; }
  public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
  }
}