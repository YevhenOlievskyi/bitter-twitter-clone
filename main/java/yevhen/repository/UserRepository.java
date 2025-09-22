package yevhen.repository;

import yevhen.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    void update(User user);
    void softDeleteById(Long id);
    void save(User user);
    Optional<User> findById(Long id);
    List<User> getUsers(int page, int size, String sortField, boolean asc);
    Optional<User> findByEmailIgnoreCase(String email);
}
