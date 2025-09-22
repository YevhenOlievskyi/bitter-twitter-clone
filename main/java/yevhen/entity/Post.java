package yevhen.entity;

import lombok.*;
import yevhen.enums.PostStatus;

import javax.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "posts")
@AllArgsConstructor
@Builder
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "text_post")
    private String textPost;

    @Column(name = "create_at")
    private LocalDateTime createAt;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "post",
            cascade = {CascadeType.PERSIST,CascadeType.MERGE},
            orphanRemoval = true,
            fetch = FetchType.EAGER)
    private List<Comment> comments;

    @Column(name = "post_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private PostStatus postStatus;

    @PrePersist
    private void onCreateDate(){
        if (createAt == null) createAt = LocalDateTime.now();
        if (postStatus == null) postStatus = PostStatus.NEW;
    }
    public void addComment(Comment comment){
        comments.add(comment);
        comment.setPost(this);
    }
}
