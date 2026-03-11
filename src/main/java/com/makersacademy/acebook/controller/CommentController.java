package com.makersacademy.acebook.controller;


import com.makersacademy.acebook.model.Comment;
import com.makersacademy.acebook.model.Post;
import com.makersacademy.acebook.repository.CommentRepository;
import com.makersacademy.acebook.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class CommentController {

    @Autowired
    CommentRepository commentRepository;

    @Autowired
    PostRepository postRepository; // helps us find which post the comment belongs to

    @PostMapping("/posts/{postId}/comments") //postId pulled from URL: @PathVariable below helps with that
    public RedirectView create(@PathVariable Long postId, @ModelAttribute
    Comment comment)
    // ModelAttribute grabs the comment content from the form

    {
        Post post = postRepository.findById(postId).get(); //finding post in database
        comment.setPost(post); //links comment to psot
        commentRepository.save(comment); //save comment to database

        return new RedirectView("/posts");
    }

}
