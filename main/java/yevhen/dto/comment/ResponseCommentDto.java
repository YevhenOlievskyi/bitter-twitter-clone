package yevhen.dto.comment;

import lombok.*;
import yevhen.enums.CommentStatus;

import java.time.LocalDateTime;
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ResponseCommentDto {
    private String comment;
    private LocalDateTime createAt;
    private CommentStatus commentStatus;
}
