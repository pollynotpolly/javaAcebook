package com.makersacademy.acebook.controller;

import com.makersacademy.acebook.model.Post;
import com.makersacademy.acebook.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Optional;

@Controller
public class PostsController {

    @Autowired
    PostRepository repository;

    @GetMapping("/posts")
    public String index(Model model) {
        //Iterable<Post> posts = repository.findAll();
        List<Post> posts = repository.findAllByOrderByCreatedAtDesc();

        model.addAttribute("posts", posts);
        model.addAttribute("post", new Post());
        return "posts/index";
    }

    @GetMapping("/posts/{id}/edit")
    public String editPost(@PathVariable Long id, Model model) {
        Post post = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Post not found"));
        model.addAttribute("post", post);
        return "posts/edit";
    }

    @PostMapping("/posts")
    public RedirectView create(@ModelAttribute Post post) {
        repository.save(post);
        return new RedirectView("/posts");
    }

    @PostMapping("/posts/{id}")
    public RedirectView updatePost(@PathVariable Long id, @ModelAttribute Post post) {
        Post existing = repository.findById(id)
                 .orElseThrow(() -> new IllegalArgumentException("Post not found: " + id));

        existing.setTitle(post.getTitle());
        existing.setContent(post.getContent());

        repository.save(existing);
        return new RedirectView("/posts");
    }


    @DeleteMapping("/posts")
    public RedirectView deletePosts(){
        repository.deleteAll();
        return new RedirectView("/posts");
    }
}
