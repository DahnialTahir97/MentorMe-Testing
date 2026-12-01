package com.mentorme.controller;

import com.mentorme.repository.FacultyRepository;
import com.mentorme.service.RegistrationService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {
    private final FacultyRepository faculties;
    private final RegistrationService registration;

    public AuthController(FacultyRepository faculties, RegistrationService registration) {
        this.faculties = faculties;
        this.registration = registration;
    }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("faculties", faculties.findAll());
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String fullName, @RequestParam String email,
                           @RequestParam String password, @RequestParam String role,
                           @RequestParam Long facultyId, Model model, RedirectAttributes redirect) {
        try {
            registration.register(fullName, email, password, role, facultyId);
            redirect.addFlashAttribute("success", "Account created. Please log in.");
            return "redirect:/login";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("faculties", faculties.findAll());
            return "register";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) return "redirect:/admin";
        if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_TUTOR"))) return "redirect:/tutor";
        return "redirect:/student";
    }
}
