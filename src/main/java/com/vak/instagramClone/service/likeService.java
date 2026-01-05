package com.vak.instagramClone.service;
import com.vak.instagramClone.model.like;
import com.vak.instagramClone.model.post;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.repository.likeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
@Transactional
public class likeService {
  private final likeRepository likeRepo;
  private final notificationService notifService;
  public likeService(likeRepository likeRepo, notificationService notifService) {
  this.likeRepo = likeRepo;
  this.notifService = notifService;
  }
  public boolean toggleLike(user currentUser, post targetPost) {
  if (likeRepo.existsByUserAndPost(currentUser, targetPost)) {
    likeRepo.deleteByUserAndPost(currentUser, targetPost);
    return false;
  } else {
    like newLike = new like(currentUser, targetPost);
    likeRepo.save(newLike);
    if (!targetPost.getUser().getId().equals(currentUser.getId())) {
    notifService.createLikeNotification(targetPost.getUser(), currentUser, targetPost);
    }
    return true;
  }
  }
  public boolean isLikedByUser(user currentUser, post targetPost) {
  return likeRepo.existsByUserAndPost(currentUser, targetPost);
  }
  public long getLikeCount(post targetPost) {
  return likeRepo.countByPost(targetPost);
  }
  public List<like> getLikesByPost(post targetPost) {
  return likeRepo.findByPostOrderByCreatedAtDesc(targetPost);
  }
  public like save(like l) {
  return likeRepo.save(l);
  }
}