package com.makersacademy.acebook.repository;

import com.makersacademy.acebook.model.Comment;
import com.makersacademy.acebook.model.CommentLike;
import com.makersacademy.acebook.model.User;
import org.springframework.data.repository.CrudRepository;

public interface CommentLikeRepository extends CrudRepository<CommentLike, Long> {
    boolean existsByCommentAndUser(Comment comment, User user);
    void deleteByComment(Comment comment);
}
