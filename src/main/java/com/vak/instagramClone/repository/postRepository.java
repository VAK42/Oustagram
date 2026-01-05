package com.vak.instagramClone.repository;
import com.vak.instagramClone.model.post;
import com.vak.instagramClone.model.user;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface postRepository extends JpaRepository<post, Long> {
  List<post> findByUserOrderByCreatedAtDesc(user user);
  Page<post> findByUserOrderByCreatedAtDesc(user user, Pageable pageable);
  @Query("SELECT p FROM post p WHERE p.user.id IN (SELECT f.following.id FROM follow f WHERE f.follower.id = :userId) OR p.user.id = :userId ORDER BY p.createdAt DESC")
  Page<post> findFeedPosts(Long userId, Pageable pageable);
  @Query("SELECT p FROM post p ORDER BY SIZE(p.likes) DESC, p.createdAt DESC")
  Page<post> findExplorePosts(Pageable pageable);
  @Query("SELECT p FROM post p WHERE p.user.id != :userId ORDER BY RANDOM()")
  Page<post> findRandomPosts(Long userId, Pageable pageable);
  long countByUser(user user);
}