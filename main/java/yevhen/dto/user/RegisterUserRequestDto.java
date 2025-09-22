package yevhen.dto.user;

import lombok.*;

import javax.validation.constraints.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class RegisterUserRequestDto {
    @Email
    @NotBlank(message = "Incorrect email")
    private String email;
    @Pattern(regexp="^[A-Za-z0-9]+$")
    @Size(min = 8,max = 16,message = "min length password=8 , max length password=16")
    private String password;
    @Size(max = 20)
    @NotBlank
    private String name;
    @Min(value = 14,message = "users under the age of 14 cannot be registered")
    private int age;
}
