package com.vak.instagramClone.service;
import com.vak.instagramClone.model.follow;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.repository.followRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
public class followService {
  private final followRepository followRepo;
  private final notificationService notifService;
  public followService(followRepository followRepo, notificationService notifService) {
  this.followRepo = followRepo;
  this.notifService = notifService;
  }
  public boolean toggleFollow(user follower, user following) {
  if (follower.getId().equals(following.getId())) {
    return false;
  }
  if (followRepo.existsByFollowerAndFollowing(follower, following)) {
    followRepo.deleteByFollowerAndFollowing(follower, following);
    return false;
  } else {
    follow newFollow = new follow(follower, following);
    followRepo.save(newFollow);
    notifService.createFollowNotification(following, follower);
    return true;
  }
  }
  public boolean isFollowing(user follower, user following) {
  return followRepo.existsByFollowerAndFollowing(follower, following);
  }
  public List<user> getFollowers(user targetUser) {
  return followRepo.findByFollowingOrderByCreatedAtDesc(targetUser)
    .stream()
    .map(follow::getFollower)
    .collect(Collectors.toList());
  }
  public List<user> getFollowing(user targetUser) {
  return followRepo.findByFollowerOrderByCreatedAtDesc(targetUser)
    .stream()
    .map(follow::getFollowing)
    .collect(Collectors.toList());
  }
  public long getFollowersCount(user targetUser) {
  return followRepo.countByFollowing(targetUser);
  }
  public long getFollowingCount(user targetUser) {
  return followRepo.countByFollower(targetUser);
  }
  public follow save(follow f) {
  return followRepo.save(f);
  }
}