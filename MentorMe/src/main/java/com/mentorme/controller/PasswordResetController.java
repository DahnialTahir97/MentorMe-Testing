package com.mentorme.controller;

import com.mentorme.service.PasswordResetService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PasswordResetController {
    private static final Logger log=LoggerFactory.getLogger(PasswordResetController.class);
    private final PasswordResetService resetService;
    public PasswordResetController(PasswordResetService resetService){this.resetService=resetService;}

    @GetMapping("/forgot-password")
    public String forgotPassword(){return "forgot-password";}

    @PostMapping("/forgot-password")
    public String sendReset(@RequestParam String email, RedirectAttributes redirect){
        try {
            resetService.requestReset(email);
        } catch (Exception ex) {
            log.error("Password reset email could not be sent.", ex);
        }
        redirect.addFlashAttribute("message", "If an account exists for that email, a password reset link will be sent. Please check your inbox and spam folder.");
        return "redirect:/forgot-password";
    }

    @GetMapping("/reset-password")
    public String resetForm(@RequestParam(required=false) String token, Model model){
        model.addAttribute("token", token == null ? "" : token);
        return "reset-password";
    }

    @PostMapping("/reset-password")
    public String reset(@RequestParam String token, @RequestParam String password,
            @RequestParam String confirmPassword, RedirectAttributes redirect, Model model){
        if (!password.equals(confirmPassword)) {
            model.addAttribute("token", token);
            model.addAttribute("error", "Passwords do not match.");
            return "reset-password";
        }
        if (password.length() < 8 || password.length() > 72) {
            model.addAttribute("token", token);
            model.addAttribute("error", "Password must be between 8 and 72 characters.");
            return "reset-password";
        }
        if (!resetService.resetPassword(token, password)) {
            model.addAttribute("error", "This reset link is invalid or has expired. Request a new link.");
            model.addAttribute("token", "");
            return "reset-password";
        }
        redirect.addFlashAttribute("success", "Your password has been reset. Please sign in.");
        return "redirect:/login";
    }
}
