package yevhen.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import yevhen.dto.comment.RequestCommentDto;
import yevhen.dto.comment.ResponseCommentDto;
import yevhen.entity.Comment;
import yevhen.mapper.CommentMapper;
import yevhen.repository.CommentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    @Transactional
    public ResponseCommentDto addComment(Long postId, RequestCommentDto commentDto) {
        Comment comment = commentRepository.addComment(postId, CommentMapper.mapToComment(commentDto));
        return CommentMapper.mapToCommentDto(comment);
    }
    @Transactional
    public ResponseCommentDto softDelete(Long id) {
        commentRepository.deleteComment(id);
        return CommentMapper.mapToCommentDto(commentRepository.findById(id));
    }
    public ResponseCommentDto getComment(Long comment_id) {
        return CommentMapper.mapToCommentDto(commentRepository.findById(comment_id));
    }

    public List<ResponseCommentDto> getComments(Long post_id) {
        List<Comment> allComments = commentRepository.findAllComments(post_id);
        return CommentMapper.mapToCommentDto(allComments);
    }
}
