package yevhen.repository.impl;

import org.springframework.stereotype.Repository;
import yevhen.entity.Comment;
import yevhen.entity.Post;
import yevhen.enums.CommentStatus;
import yevhen.exсeptions.CommentNotFoundException;
import yevhen.exсeptions.PostNotFoundException;
import yevhen.repository.CommentRepository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class CommentRepositoryImpl implements CommentRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Comment addComment(Long post_id, Comment comment) {
        Post post = entityManager.find(Post.class, post_id);
        if (post == null) {throw new PostNotFoundException("Post not found");}
        post.addComment(comment);
        entityManager.persist(comment);
        return comment;
    }

    @Override
    public Comment findById(Long id) {
        Comment comment = entityManager.find(Comment.class, id);
        if (comment.getCommentStatus() == CommentStatus.DELETE) throw new CommentNotFoundException("Comment not found by id: " + id);
        return comment;
    }

    @Override
    public void deleteComment(Long id) {
        Comment comment = entityManager.find(Comment.class, id);
        if (comment == null) throw new CommentNotFoundException("comment not found by id="+ id);
        comment.setCommentStatus(CommentStatus.DELETE);
    }

    @Override
    public List<Comment> findAllComments(Long post_id) {
        Post post = entityManager.find(Post.class, post_id);
        List<Comment> comments = post.getComments();
        return comments;
    }
}
