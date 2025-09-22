package yevhen.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import yevhen.config.secutity.MyUserDetails;
import yevhen.dto.user.RegisterUserRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import yevhen.dto.post.ResponsePostDto;
import yevhen.dto.user.UserRequestUpdateDto;
import yevhen.dto.user.UserResponseDto;
import yevhen.service.PostService;
import yevhen.service.UserService;

import java.util.List;
import java.util.Random;

@RestController
@RequestMapping(path = "/api/users")

@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final PostService postService;
    @GetMapping("/{id}/posts")
    public ResponseEntity<List<ResponsePostDto>> getPosts(@PathVariable Long id){
        return ResponseEntity.ok(postService.getPostsByUserId(id));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        userService.deleteUserById(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping
    public ResponseEntity<UserRequestUpdateDto> update(@RequestBody UserRequestUpdateDto userRequestUpdateDto,
                                          @AuthenticationPrincipal MyUserDetails userDetails){
        userService.updateUser(userDetails.getId(),userRequestUpdateDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userRequestUpdateDto);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAll(@RequestParam int page,
                                                        @RequestParam int size,
                                                        @RequestParam String sortBy,
                                                        @RequestParam boolean asc){
        List<UserResponseDto> allUser = userService.getAllUserSortBy(page,size,sortBy,asc);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(allUser);
    }
    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> getUserByEmail(@AuthenticationPrincipal MyUserDetails userDetails){
        return ResponseEntity.ok(userService.getUserByEmail(userDetails.getUsername()));
    }

}
