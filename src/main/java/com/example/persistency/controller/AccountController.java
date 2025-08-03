package com.example.persistency.controller;

import com.example.persistency.exception.BookNotFoundException;
import com.example.persistency.exception.NoAccountFoundException;
import com.example.persistency.model.Account;
import com.example.persistency.model.Book;
import org.springframework.validation.BindingResult;
import com.example.persistency.repository.AccountRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.constraints.Null;
import jakarta.validation.Valid; // (for Jakarta EE 9+)
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AccountController {

    @Autowired
    private AccountRepository accountRepository;

//     Show registration form
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("account", new Account());
        return "register";
    }



    @PostMapping("/register")
    public String registerAccount(@Valid @ModelAttribute("account") Account account,
                                  BindingResult result,
                                  Model model) {
        if (accountRepository.findByPhoneNumber(account.getPhoneNumber()).isPresent()) {
            model.addAttribute("error", "Phone number already registered");
            return "register";
        }

        if (result.hasErrors()) {
            model.addAttribute("error", "All fields are required");
            return "register";
        }

        accountRepository.save(account);
        return "redirect:/login";
    }
    // Show login form
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("account", new Account());
        return "login";
    }


    @PostMapping("/login")
    public String login(@ModelAttribute("account") Account formAccount, Model model, HttpSession session) {
        Account account = accountRepository.findByPhoneNumber(formAccount.getPhoneNumber()).orElse(null);

        if (account != null && account.getPassword().equals(formAccount.getPassword())) {
            session.setAttribute("loggedInUser", account);
            return "redirect:/books";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login"; // Re-render login page with error
        }
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
