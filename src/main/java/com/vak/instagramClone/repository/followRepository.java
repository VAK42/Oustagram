package com.vak.instagramClone.repository;
import com.vak.instagramClone.model.follow;
import com.vak.instagramClone.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface followRepository extends JpaRepository<follow, Long> {
  Optional<follow> findByFollowerAndFollowing(user follower, user following);
  boolean existsByFollowerAndFollowing(user follower, user following);
  List<follow> findByFollowerOrderByCreatedAtDesc(user follower);
  List<follow> findByFollowingOrderByCreatedAtDesc(user following);
  long countByFollower(user follower);
  long countByFollowing(user following);
  void deleteByFollowerAndFollowing(user follower, user following);
}