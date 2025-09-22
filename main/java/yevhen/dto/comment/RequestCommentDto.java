package yevhen.dto.comment;

import lombok.*;

import javax.validation.constraints.NotBlank;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class RequestCommentDto {
    @NotBlank
    private String comment;
}
