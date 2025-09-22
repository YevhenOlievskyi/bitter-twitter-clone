package yevhen.entity;
import lombok.*;
import yevhen.enums.UserRole;
import yevhen.enums.UserStatus;
import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Getter
@Setter
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false,length = 100)
    private String name;

    @Column(name = "email",nullable = false,unique = true)
    private String email;

    @Column(name = "password",nullable = false)
    private String password;

    @Column(nullable = false)
    private int age;

    @Column(name = "country")
    private String country;

    @Column(name = "role",nullable = false)
    @Enumerated(EnumType.STRING)
    private UserRole role;

    @Column(name = "createAt", nullable = false)
    private LocalDateTime createAt;

    @OneToMany(mappedBy = "user", cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            orphanRemoval = true,fetch = FetchType.LAZY)
    private List<Post> posts = new ArrayList<>();

    @Column(name = "user_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private UserStatus userStatus;


    @PrePersist
    private void onCreate(){
        if (createAt == null) createAt = LocalDateTime.now();
        if (userStatus == null) userStatus = UserStatus.ACTIVE;
        if (role == null) role = UserRole.USER;
    }
    public void addPost(Post post){
        posts.add(post);
        post.setUser(this);
    }
}
