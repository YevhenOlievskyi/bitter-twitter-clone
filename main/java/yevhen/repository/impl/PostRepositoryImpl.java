package yevhen.repository.impl;
import org.springframework.stereotype.Repository;
import yevhen.entity.Comment;
import yevhen.entity.Post;
import yevhen.entity.User;
import yevhen.enums.CommentStatus;
import yevhen.enums.PostStatus;
import yevhen.enums.UserStatus;
import yevhen.exсeptions.PostNotFoundException;
import yevhen.exсeptions.UserNotFoundException;
import yevhen.repository.PostRepository;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@Repository
public class PostRepositoryImpl implements PostRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Post savePost(Long userId, Post post) {
        User user = entityManager.find(User.class,userId);
        if (user == null || user.getUserStatus() == UserStatus.DELETE) throw new UserNotFoundException("user not found by userId="+userId);
        user.addPost(post);
        entityManager.persist(post);
        return post;
    }

    @Override
    public List<Post> getPosts(Long userId) {
        return entityManager.createQuery("select p from Post p " +
                        "where p.user.id = :userId and p.user.userStatus = :userStatus" +
                        " and (p.postStatus = :statusUpdate or p.postStatus = :statusNew)", Post.class)
                .setParameter("userId", userId)
                .setParameter("statusUpdate",PostStatus.UPDATE)
                .setParameter("statusNew",PostStatus.NEW)
                .setParameter("userStatus",UserStatus.ACTIVE)
                .getResultList();
    }

    @Override
    public void deletePost(Long postId) {
        Post post = entityManager.find(Post.class, postId);
        if (post == null || post.getUser().getUserStatus() == UserStatus.DELETE)
            throw new PostNotFoundException("post not found by id="+ postId);
        post.setPostStatus(PostStatus.DELETE);
        for (Comment comment: post.getComments()){
            comment.setCommentStatus(CommentStatus.DELETE);
        }

    }

    @Override
    public Optional<Post> getPostById(Long postId) {
        Post post = entityManager.find(Post.class, postId);
        if (post == null || post.getUser().getUserStatus() == UserStatus.DELETE)
            throw new PostNotFoundException("post not found by id=" + postId);
        return post.getPostStatus() == PostStatus.NEW ||
                post.getPostStatus() == PostStatus.UPDATE ?
                Optional.of(post) : Optional.empty();
    }

    @Override
    public Post updatePost(Post post) {
        Post post1 = entityManager.find(Post.class, post.getId());
        post1.setPostStatus(PostStatus.UPDATE);
        post1.setName(post.getName());
        post1.setTextPost(post.getTextPost());
        return post1;
    }

}
