package yevhen.dto.user;

import lombok.*;
import yevhen.enums.UserRole;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
    public class UserResponseDto {
    private String name;
    private String email;
    private String country;
    private int age;
    private LocalDateTime createAt;
    private UserRole userRole;
}
