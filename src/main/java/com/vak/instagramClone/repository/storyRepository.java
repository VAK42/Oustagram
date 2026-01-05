package com.vak.instagramClone.repository;
import com.vak.instagramClone.model.story;
import com.vak.instagramClone.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface storyRepository extends JpaRepository<story, Long> {
  @Query("SELECT s FROM story s WHERE s.user = :user AND s.expiresAt > :now ORDER BY s.createdAt DESC")
  List<story> findActiveByUser(user user, LocalDateTime now);
  @Query("SELECT DISTINCT s.user FROM story s WHERE s.expiresAt > :now AND (s.user.id IN (SELECT f.following.id FROM follow f WHERE f.follower.id = :userId) OR s.user.id = :userId)")
  List<user> findUsersWithActiveStories(Long userId, LocalDateTime now);
  @Query("SELECT s FROM story s WHERE s.user.id IN (SELECT f.following.id FROM follow f WHERE f.follower.id = :userId) AND s.expiresAt > :now ORDER BY s.createdAt DESC")
  List<story> findFeedStories(Long userId, LocalDateTime now);
  List<story> findByUserOrderByCreatedAtDesc(user user);
}