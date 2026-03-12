package com.makersacademy.acebook.controller;

import com.makersacademy.acebook.model.Comment;
import com.makersacademy.acebook.model.Post;
import com.makersacademy.acebook.model.User;
import com.makersacademy.acebook.repository.CommentRepository;
import com.makersacademy.acebook.repository.PostRepository;
import com.makersacademy.acebook.repository.UserRepository;
import com.makersacademy.acebook.model.Like;
import com.makersacademy.acebook.repository.LikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.view.RedirectView;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;


@Controller
public class PostsController {

    @Autowired
    PostRepository repository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    LikeRepository likeRepository;

    @Autowired
    CommentRepository commentRepository;

    @GetMapping("/posts")
    public String index(Model model) {
        //Iterable<Post> posts = repository.findAll();
        List<Post> posts = repository.findAllByOrderByCreatedAtDesc();

        posts.forEach(post -> {
            if (post.getImageFilename() != null && !post.getImageFilename().isEmpty()) {
                Path imagePath = Paths.get(System.getProperty("user.dir"), "src/main/resources/static/images/post", post.getImageFilename());
                if (!Files.exists(imagePath)) {
                    post.setImageFilename(null);
                }
            }
        });

        model.addAttribute("posts", posts);
        model.addAttribute("post", new Post());
        model.addAttribute("newComment", new Comment()); //creating empty comment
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
    public RedirectView create(@ModelAttribute Post post, @RequestParam(required = false) MultipartFile image, @AuthenticationPrincipal OidcUser principal) throws IOException {
        User user = userRepository.findByUsername(principal.getEmail());
        post.setUser(user);

        if (image != null && !image.isEmpty()) {
            String filename = UUID.randomUUID() + "_" + image.getOriginalFilename();
            Path uploadPath = Paths.get(System.getProperty("user.dir"), "src/main/resources/static/images/post", filename);
            Files.createDirectories(uploadPath.getParent());
            Files.copy(image.getInputStream(), uploadPath, StandardCopyOption.REPLACE_EXISTING);
            post.setImageFilename(filename);
        }

        repository.save(post);
        return new RedirectView("/posts");
    }
    @Transactional
    @PostMapping("/posts/delete")
    public RedirectView deletePost(@RequestParam Long id) {
        Post post = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Post not found: " + id));

        commentRepository.deleteByPost(post);
        likeRepository.deleteByPost(post);
        repository.delete(post);

        return new RedirectView("/posts");
    }
      
    @PostMapping("/posts/{id}")
    public RedirectView updatePost(@PathVariable Long id, @ModelAttribute Post post) {
        Post existing = repository.findById(id)
                 .orElseThrow(() -> new IllegalArgumentException("Post not found: " + id));

        existing.setContent(post.getContent());

        repository.save(existing);
        return new RedirectView("/posts");
    }

    @PostMapping("/posts/{id}/like")
    public RedirectView likePost(@PathVariable Long id, @AuthenticationPrincipal OidcUser principal) {

        Post post = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Post not found: " + id));

        User user = userRepository.findByUsername(principal.getEmail());

        if (!likeRepository.existsByPostAndUser(post, user)) {
            Like like = new Like();
            like.setPost(post);
            like.setUser(user);
            likeRepository.save(like);

            post.setLikes(post.getLikes() + 1);
            repository.save(post);
        }

        return new RedirectView("/posts");
    }
}



