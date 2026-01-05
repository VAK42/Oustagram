package com.vak.instagramClone.repository;
import com.vak.instagramClone.model.like;
import com.vak.instagramClone.model.post;
import com.vak.instagramClone.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface likeRepository extends JpaRepository<like, Long> {
  Optional<like> findByUserAndPost(user user, post post);
  boolean existsByUserAndPost(user user, post post);
  List<like> findByPostOrderByCreatedAtDesc(post post);
  long countByPost(post post);
  void deleteByUserAndPost(user user, post post);
}