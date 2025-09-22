package yevhen.entity;


import lombok.*;
import yevhen.enums.CommentStatus;

import javax.persistence.*;
import java.time.LocalDateTime;

import static javax.persistence.GenerationType.IDENTITY;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "comments")
public class Comment {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;
    @Column(name = "comment", nullable = false)
    private String comment;
    @Column(name = "createAt",nullable = false)
    private LocalDateTime createAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "comment_status",nullable = false)
    private CommentStatus commentStatus;
    @PrePersist
    private void onCreateInit(){
        if (createAt == null) createAt = LocalDateTime.now();
        if (commentStatus == null) commentStatus = CommentStatus.ACTIVE;
    }
}
