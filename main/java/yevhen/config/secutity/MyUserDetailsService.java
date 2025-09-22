package yevhen.config.secutity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import yevhen.entity.User;
import yevhen.exсeptions.UserNotFoundException;
import yevhen.repository.impl.UserRepositoryImpl;

@Service
public class MyUserDetailsService implements UserDetailsService {
    private final UserRepositoryImpl userRepository;
    @Autowired
    public MyUserDetailsService(UserRepositoryImpl userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmailIgnoreCase(username)
                .orElseThrow(() -> new UserNotFoundException("user not found by email=" + username));
        return new MyUserDetails(user);
    }
}
