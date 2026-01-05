package com.vak.instagramClone.repository;
import com.vak.instagramClone.model.post;
import com.vak.instagramClone.model.savedPost;
import com.vak.instagramClone.model.user;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface savedPostRepository extends JpaRepository<savedPost, Long> {
  Optional<savedPost> findByUserAndPost(user user, post post);
  boolean existsByUserAndPost(user user, post post);
  Page<savedPost> findByUserOrderByCreatedAtDesc(user user, Pageable pageable);
  void deleteByUserAndPost(user user, post post);
}