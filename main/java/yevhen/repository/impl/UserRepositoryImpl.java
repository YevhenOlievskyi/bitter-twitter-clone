package yevhen.repository.impl;
import org.springframework.stereotype.Repository;
import yevhen.entity.Comment;
import yevhen.entity.Post;
import yevhen.entity.User;
import yevhen.enums.CommentStatus;
import yevhen.enums.PostStatus;
import yevhen.enums.UserStatus;
import yevhen.exсeptions.UserNotFoundException;
import yevhen.repository.UserRepository;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void update(User user) {
        entityManager.merge(user);
    }

    @Override
    public void softDeleteById(Long id) {
        User user = entityManager.find(User.class, id);
        if (user == null) throw new UserNotFoundException("user not found:");
        user.setUserStatus(UserStatus.DELETE);
        List<Post> posts = user.getPosts();
        for (Post post:posts){
            post.setPostStatus(PostStatus.DELETE);
            for (Comment comment:post.getComments()){
                comment.setCommentStatus(CommentStatus.DELETE);
            }
        }
    }
    @Override
    public void save(User user) {
         entityManager.persist(user);
    }


    @Override
    public Optional<User> findById(Long id) {
        return Optional.of(entityManager.find(User.class,id));
    }

    @Override
    public List<User> getUsers(int page, int size, String sortField, boolean asc) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<User> cq = cb.createQuery(User.class);
        Root<User> root = cq.from(User.class);

        if (asc) {
            cq.orderBy(cb.asc(root.get(sortField)));
        } else {
            cq.orderBy(cb.desc(root.get(sortField)));
        }

        return entityManager.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public Optional<User> findByEmailIgnoreCase(String email) {
        User singleResult = entityManager.createQuery("select u from User u " +
                        "where u.email = :email " +
                        "and u.userStatus =:activeStatus", User.class)
                .setParameter("email", email)
                .setParameter("activeStatus", UserStatus.ACTIVE)
                .getSingleResult();
        return Optional.of(singleResult);
    }

}
