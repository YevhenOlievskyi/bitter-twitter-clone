package yevhen.dto.post;

import lombok.*;
import yevhen.enums.PostStatus;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponsePostDto {
    private String name;
    private String textPost;
    private LocalDateTime createAt;
    private PostStatus postStatus;
}
