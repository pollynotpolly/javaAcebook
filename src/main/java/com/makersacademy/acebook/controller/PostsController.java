package com.makersacademy.acebook.controller;

import com.makersacademy.acebook.model.Post;
import com.makersacademy.acebook.model.User;
import com.makersacademy.acebook.repository.PostRepository;
import com.makersacademy.acebook.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.List;

@Controller
public class PostsController {

    @Autowired
    PostRepository repository;

    @Autowired
    UserRepository userRepository;

    @GetMapping("/posts")
    public String index(Model model) {
        //Iterable<Post> posts = repository.findAll();
        List<Post> posts = repository.findAllByOrderByCreatedAtDesc();

        model.addAttribute("posts", posts);
        model.addAttribute("post", new Post());
        return "posts/index";
    }

    @PostMapping("/posts")
    public RedirectView create(@ModelAttribute Post post, @AuthenticationPrincipal OidcUser principal) {
        System.out.println("Principal email: " + principal.getEmail());
        User user = userRepository.findByUsername(principal.getEmail());
        System.out.println("Found user: " + user);
        post.setUser(user);
        repository.save(post);
        return new RedirectView("/posts");
    }

    @DeleteMapping("/posts")
    public RedirectView deletePosts(){
        repository.deleteAll();
        return new RedirectView("/posts");
    }
}
