package yevhen.dto.user;

import lombok.*;

import javax.validation.constraints.Email;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestUpdateDto {
    @NotBlank(message = "name cannot empty")
    private String name;
    @NotBlank
    private String country;
    @Email
    @NotBlank
    private String email;
    @Min(14)
    private int age;


}
