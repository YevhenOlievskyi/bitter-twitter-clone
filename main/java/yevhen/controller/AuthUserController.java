package yevhen.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import yevhen.dto.user.LoginRequestUser;
import yevhen.dto.user.RegisterUserRequestDto;
import yevhen.dto.user.UserResponseDto;
import yevhen.service.UserService;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthUserController {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterUserRequestDto requestDto){
        userService.saveUser(requestDto);
        return ResponseEntity.ok("User registered successfully");
    }


    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> loginUser(@Valid @RequestBody LoginRequestUser requestUser){
        Authentication authRequest = new UsernamePasswordAuthenticationToken(
                requestUser.getLogin(),
                requestUser.getPassword()
        );
        Authentication authResult = authenticationManager.authenticate(authRequest);

        SecurityContextHolder.getContext().setAuthentication(authResult);
        return ResponseEntity.ok(userService.getUserByEmail(requestUser.getLogin()));
    }
}
