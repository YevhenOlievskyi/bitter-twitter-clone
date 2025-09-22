package yevhen.repository;

import org.springframework.stereotype.Repository;
import yevhen.entity.Comment;

import javax.persistence.EntityManager;
import java.util.List;

public interface CommentRepository {
    Comment addComment(Long post_id, Comment comment);
    Comment findById(Long id);
    void  deleteComment(Long id);
    List<Comment> findAllComments(Long post_id);
}
