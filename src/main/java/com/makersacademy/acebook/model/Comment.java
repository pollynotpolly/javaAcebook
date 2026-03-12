package com.makersacademy.acebook.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Entity
@Getter
@Setter
@Table(name = "comments") // links this class to the comments table in the database

public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto generates a unique id for each comment
    private Long id;

    private String content;

    @Column (name = "likes")
    private int likes = 0;

    @ManyToOne
    @JoinColumn(name = "post_id") // the foreign key column in the comments table
    private Post post;

    public Comment() {}

        public Comment(String content) {
                this.content = content;
        }


}
