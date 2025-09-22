package yevhen.repository;

import yevhen.entity.Post;

import java.util.List;
import java.util.Optional;

public interface PostRepository {
    List<Post> getPosts(Long userId);
    void deletePost(Long postId);
    Optional<Post> getPostById(Long postId);
    Post updatePost(Post post);
    Post savePost(Long userId, Post post);
}
