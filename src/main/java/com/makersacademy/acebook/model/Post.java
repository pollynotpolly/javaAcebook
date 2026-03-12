package com.makersacademy.acebook.model;

import jakarta.persistence.*;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Getter
@Setter
@Table(name = "POSTS")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String content;

    @Column (name = "likes")
    private int likes = 0;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "image_filename")
    private String imageFilename;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Post{id=" + id + ", content='" + content + "'}";
    }

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Post() {}

    public Post(String content) {
        this.content = content;

    }

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL) // comments are deleted if posts deleted
    private List<Comment> comments = new ArrayList<>();

}
