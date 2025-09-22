package yevhen.dto.post;

import lombok.*;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RequestPostDto {
    @NotNull
    private String name;
    @NotBlank
    private String textPost;
}
