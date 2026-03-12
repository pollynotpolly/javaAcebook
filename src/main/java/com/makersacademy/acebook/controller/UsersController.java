package com.makersacademy.acebook.controller;

import com.makersacademy.acebook.model.Post;
import com.makersacademy.acebook.model.User;
import com.makersacademy.acebook.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

@RestController
public class UsersController {
    @Autowired
    UserRepository userRepository;

    @GetMapping("/users/after-login")
    public RedirectView afterLogin() {
        DefaultOidcUser principal = (DefaultOidcUser) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        String username = (String) principal.getAttributes().get("email");
        userRepository
                .findUserByUsername(username)
                .orElseGet(() -> userRepository.save(new User(username)));

        return new RedirectView("/profile");
    }

    @GetMapping("/profile")
    public ModelAndView homeView( @AuthenticationPrincipal OidcUser principal){
        ModelAndView modelAndView = new ModelAndView("profile");
        User user = userRepository.findByUsername(principal.getEmail());
        modelAndView.addObject("user", user);
        return modelAndView;
    }

    // using authentication principal to check against email spo user can update personal info set to them
    // Oidc is an OAuht interface and the @ is a springboot security thing
    @PostMapping("/profile")
    public RedirectView update(@ModelAttribute User user, @AuthenticationPrincipal OidcUser principal) {
        User userUpdate = userRepository.findByUsername(principal.getEmail());
        userUpdate.setName(user.getName());
        userUpdate.setBio(user.getBio());
        userUpdate.setImageFilename(user.getImageFilename());
        userRepository.save(userUpdate);
        return new RedirectView("/profile");
    }

}
