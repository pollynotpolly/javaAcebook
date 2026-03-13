package com.makersacademy.acebook.controller;

import com.makersacademy.acebook.model.Post;
import com.makersacademy.acebook.model.User;
import com.makersacademy.acebook.repository.PostRepository;
import com.makersacademy.acebook.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
public class UsersController {
    @Autowired
    UserRepository userRepository;

    @Autowired
    PostRepository postRepository;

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

        return new RedirectView("/posts");
    }

    @GetMapping("/profile")
    public ModelAndView homeView( @AuthenticationPrincipal OidcUser principal){
        ModelAndView modelAndView = new ModelAndView("profile");
        User user = userRepository.findByUsername(principal.getEmail());

        //Check that the image file still exists, if it doesn't show the placeholder
        if (user.getImageFilename() != null && !user.getImageFilename().equals("placeholder.png")) {
            Path imagePath = Paths.get(System.getProperty("user.dir"), "src/main/resources/static/images/profile", user.getImageFilename());
            if (!Files.exists(imagePath)) {
                user.setImageFilename("placeholder.png");
            }
        }


        List<Post> posts = postRepository.findAllByOrderByCreatedAtDesc();
        List<Post> latestPosts = posts.stream()
                .filter(p -> p.getUser() != null && p.getUser().getUsername().equals(user.getUsername()))
                .limit(3)
                .collect(Collectors.toList());

        modelAndView.addObject("latestPosts", latestPosts);

        modelAndView.addObject("user", user);
        return modelAndView;
    }

    // using authentication principal to check against email spo user can update personal info set to them
    // Oidc is an OAuht interface and the @ is a springboot security thing
    @PostMapping("/profile")
    public RedirectView update(@ModelAttribute User user, @RequestParam(required = false) MultipartFile image, @AuthenticationPrincipal OidcUser principal) throws IOException {
        User userUpdate = userRepository.findByUsername(principal.getEmail());
        userUpdate.setName(user.getName());
        userUpdate.setBio(user.getBio());

        if (image != null && !image.isEmpty()) {
            String filename = UUID.randomUUID() + "_" + image.getOriginalFilename();
            Path uploadPath = Paths.get(System.getProperty("user.dir"), "src/main/resources/static/images/profile", filename);            Files.createDirectories(uploadPath.getParent());
            Files.copy(image.getInputStream(), uploadPath, StandardCopyOption.REPLACE_EXISTING);
            userUpdate.setImageFilename(filename);
        }

        userRepository.save(userUpdate);
        return new RedirectView("/profile");
    }

}
