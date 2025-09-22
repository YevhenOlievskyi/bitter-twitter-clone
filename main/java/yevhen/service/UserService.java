package yevhen.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import yevhen.dto.user.RegisterUserRequestDto;
import org.springframework.stereotype.Service;
import yevhen.dto.user.UserRequestUpdateDto;
import yevhen.dto.user.UserResponseDto;
import yevhen.entity.User;
import yevhen.exсeptions.UserNotFoundException;
import yevhen.mapper.UserMapper;
import yevhen.repository.UserRepository;

import javax.transaction.Transactional;
import java.util.*;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void saveUser(RegisterUserRequestDto requestDto){
        requestDto.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        User user = UserMapper.fromDtoToEntity(requestDto);
        userRepository.save(user);
    }


    @Transactional
    public void updateUser(Long userId, UserRequestUpdateDto requestUpdateDto){
        User user = UserMapper.fromDtoToEntity(requestUpdateDto);
        user.setId(userId);
        userRepository.update(user);
    }


    @Transactional
    public void deleteUserById(Long userId){
        userRepository.softDeleteById(userId);
    }


    public UserResponseDto getUserByEmail(String email){
        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new UserNotFoundException("user not found by email=" + email));
        return UserMapper.mapToUserResponseDto(user);
    }

    public UserResponseDto getUserById(Long user_id){
        User user = userRepository.findById(user_id)
                .orElseThrow(() -> new UserNotFoundException("user not found by id=" + user_id));
        return UserMapper.mapToUserResponseDto(user);
    }

    public List<UserResponseDto> getAllUserSortBy(int page,int size,String sortBy,boolean asc){
        return UserMapper.toListResponseDtoFromEntity(userRepository.getUsers(page,size,sortBy,asc));
    }
}
