package com.coworking.controller;

import com.coworking.form.RegisterForm;
import com.coworking.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegisterController {

    private static final Logger log = LoggerFactory.getLogger(RegisterController.class);

    private final UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String showRegistrationForm(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        return "register";
    }

    @PostMapping
    public String registerUser(@Valid RegisterForm registerForm,
                               BindingResult bindingResult,
                               Model model) {

        log.info("Попытка регистрации: {}", registerForm.getEmail());

        if (!registerForm.isPasswordMatching()) {
            bindingResult.rejectValue("confirmPassword", "error.registerForm", "Пароли не совпадают");
        }

        if (userService.emailExists(registerForm.getEmail())) {
            bindingResult.rejectValue("email", "error.registerForm", "Пользователь с таким email уже существует");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("registerForm", registerForm);
            return "register";
        }

        userService.registerFromForm(registerForm);
        log.info("Пользователь успешно зарегистрирован: {}", registerForm.getEmail());

        return "redirect:/login?registered=true";
    }
}