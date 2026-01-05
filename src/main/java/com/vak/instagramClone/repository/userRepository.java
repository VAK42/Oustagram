package com.vak.instagramClone.repository;
import com.vak.instagramClone.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface userRepository extends JpaRepository<user, Long> {
  Optional<user> findByUsername(String username);
  Optional<user> findByEmail(String email);
  boolean existsByUsername(String username);
  boolean existsByEmail(String email);
  @Query("SELECT u FROM user u WHERE LOWER(u.username) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :query, '%'))")
  List<user> searchUsers(String query);
  @Query("SELECT u FROM user u WHERE u.id NOT IN (SELECT f.following.id FROM follow f WHERE f.follower.id = :userId) AND u.id != :userId ORDER BY RANDOM()")
  List<user> findSuggestedUsers(Long userId);
}