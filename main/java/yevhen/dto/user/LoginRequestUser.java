package yevhen.dto.user;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import javax.validation.constraints.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestUser {
    @Size(min = 8,max = 16,message = "min length = 8 , max length = 16")
    @NotBlank(message = "login cannot empty")
    @Email
    private String login;
    @Size(min = 8,max = 16,message = "min length = 8 , max length = 16")
    @NotBlank(message = "password cannot empty")
    private String password;
}
