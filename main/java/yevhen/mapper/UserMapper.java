package yevhen.mapper;

import yevhen.dto.user.RegisterUserRequestDto;
import yevhen.dto.user.UserRequestUpdateDto;
import yevhen.dto.user.UserResponseDto;
import yevhen.entity.User;

import java.util.ArrayList;
import java.util.List;

public class UserMapper {
    public static UserDto mapToDto(User user){
        return new UserDto(user.getName(),
                            user.getAge(),
                            user.getCountry());
    }

    public static User fromDtoToEntity(RegisterUserRequestDto requestDto){
        return User.builder()
                .name(requestDto.getName())
                .email(requestDto.getEmail())
                .password(requestDto.getPassword())
                .age(requestDto.getAge())
                .build();
    }
    public static User fromDtoToEntity(UserRequestUpdateDto requestDto){
        return User.builder()
                .name(requestDto.getName())
                .email(requestDto.getEmail())
                .country(requestDto.getCountry())
                .age(requestDto.getAge())
                .build();
    }
    public static UserResponseDto mapToUserResponseDto(User user){
        return UserResponseDto.builder()
                .age(user.getAge())
                .email(user.getEmail())
                .country(user.getCountry())
                .userRole(user.getRole())
                .createAt(user.getCreateAt())
                .name(user.getName())
                .build();
    }

    public static List<UserResponseDto> toListResponseDtoFromEntity(List<User> all) {
        List<UserResponseDto> list = new ArrayList<>();
        for (User user:all) list.add(mapToUserResponseDto(user));
        return list;
    }
}
