package yevhen.mapper;

import yevhen.dto.comment.RequestCommentDto;
import yevhen.dto.comment.ResponseCommentDto;
import yevhen.entity.Comment;

import java.util.ArrayList;
import java.util.List;

public class CommentMapper {
    public static Comment mapToComment(RequestCommentDto commentDto) {
        return Comment.builder()
                .comment(commentDto.getComment())
                .build();
    }

    public static ResponseCommentDto mapToCommentDto(Comment comment) {
        return ResponseCommentDto.builder()
                .comment(comment.getComment())
                .commentStatus(comment.getCommentStatus())
                .createAt(comment.getCreateAt())
                .build();
    }

    public static List<ResponseCommentDto> mapToCommentDto(List<Comment> comments) {
        List<ResponseCommentDto> responseCommentDtos = new ArrayList<>();
        for (Comment comment : comments) {
            responseCommentDtos.add(mapToCommentDto(comment));
        }
        return responseCommentDtos;
    }
}
