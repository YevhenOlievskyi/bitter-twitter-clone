package yevhen.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import yevhen.dto.comment.ResponseCommentDto;
import yevhen.dto.post.RequestPostDto;
import yevhen.dto.post.ResponsePostDto;
import yevhen.service.CommentService;
import yevhen.service.PostService;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;
    private final CommentService commentService;
    @GetMapping("/{id}/comments")
    public ResponseEntity<List<ResponseCommentDto>> getComments(@PathVariable Long id){
        return ResponseEntity.ok(commentService.getComments(id));
    }

    @PostMapping("/{user_id}")
    public ResponseEntity<ResponsePostDto> createPost(@RequestBody RequestPostDto postDto,
                                                      @PathVariable Long user_id) {
        return ResponseEntity.ok(postService.addPost(user_id, postDto));
    }

    @GetMapping("/{post_id}")
    public ResponseEntity<ResponsePostDto> getPostById(@PathVariable Long post_id){
        return ResponseEntity.ok(postService.getPost(post_id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePostById(@PathVariable Long id){
        postService.deletePost(id);
        return ResponseEntity.ok("post delete:");
    }
    @PutMapping("/{id}")
    public ResponseEntity<ResponsePostDto> updatePost(@PathVariable Long id, @RequestBody RequestPostDto postDto){
        return ResponseEntity.ok(postService.updatePost(id, postDto));
    }
}
