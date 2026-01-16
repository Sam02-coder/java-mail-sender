package com.java.mail.controller;

import com.java.mail.dto.UserDTO;
import com.java.mail.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class EmailController {

    private final UserService userService;

    // Load registration page
    @GetMapping("/")
    public String registerPage(Model model) {
        model.addAttribute("user", new UserDTO());
        return "main";
    }

    // Load OTP page
    @GetMapping("/otp")
    public String otpPage() {
        return "otp";
    }

    // Send OTP
    @PostMapping("/send-otp")
    public String sendOtp(
            @Valid @ModelAttribute("user") UserDTO dto,
            BindingResult result,
            RedirectAttributes attributes) {

        if (result.hasErrors()) {
            return "main";
        }

        userService.sendOtp(dto);
        attributes.addFlashAttribute("email", dto.getEmail());
        return "redirect:/otp";
    }

    // Verify OTP
    @PostMapping("/otp")
    public String verifyOtp(@RequestParam String email,
                            @RequestParam int otp,
                            RedirectAttributes attributes) {

        if (userService.verifyOtp(email, otp)) {
            attributes.addFlashAttribute("email", email);
            return "redirect:/welcome";
        }

        attributes.addFlashAttribute("message", "Invalid or Expired OTP");
        attributes.addFlashAttribute("email", email);
        return "redirect:/otp";
    }

    // Welcome page
    @GetMapping("/welcome")
    public String welcome(@ModelAttribute("email") String email, Model model) {
        model.addAttribute("email", email);
        return "welcome";
    }
}
