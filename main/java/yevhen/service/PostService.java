package yevhen.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import yevhen.dto.post.RequestPostDto;
import yevhen.dto.post.ResponsePostDto;
import yevhen.entity.Post;
import yevhen.exсeptions.PostNotFoundException;
import yevhen.mapper.PostMapper;
import yevhen.repository.PostRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Transactional
    public ResponsePostDto addPost(Long user_id, RequestPostDto requestPostDto){
        Post postost = postRepository.savePost(user_id, PostMapper.mapToEntity(requestPostDto));
        return PostMapper.mapToResponse(postost);
    }

    @Transactional
    public void deletePost(Long post_id){
        postRepository.deletePost(post_id);
    }


    @Transactional
    public ResponsePostDto updatePost(Long post_id,RequestPostDto requestPostDto){
        Post post = PostMapper.mapToEntity(requestPostDto);
        post.setId(post_id);
        Post post1 = postRepository.updatePost(post);
        return PostMapper.mapToResponse(post1);
    }

    public List<ResponsePostDto> getPostsByUserId(Long user_id){
        List<Post> posts = postRepository.getPosts(user_id);
        List<ResponsePostDto> responsePostDtos = new ArrayList<>();
        return PostMapper.mapToListResponse(posts,responsePostDtos);
    }

    public ResponsePostDto getPost(Long id){
        Post post = postRepository.getPostById(id)
                .orElseThrow(() -> new PostNotFoundException("post not found by postId=" + id));
        return PostMapper.mapToResponse(post);
    }
}
