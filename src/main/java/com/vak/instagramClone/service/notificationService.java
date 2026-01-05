package com.vak.instagramClone.service;
import com.vak.instagramClone.model.notification;
import com.vak.instagramClone.model.post;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.repository.notificationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
@Transactional
public class notificationService {
  private final notificationRepository notifRepo;
  public notificationService(notificationRepository notifRepo) {
  this.notifRepo = notifRepo;
  }
  public void createLikeNotification(user recipient, user actor, post targetPost) {
  notification notif = new notification(recipient, actor, "LIKE", targetPost);
  notifRepo.save(notif);
  }
  public void createFollowNotification(user recipient, user actor) {
  notification notif = new notification(recipient, actor, "FOLLOW");
  notifRepo.save(notif);
  }
  public Page<notification> getNotifications(user currentUser, int page, int size) {
  Pageable pageable = PageRequest.of(page, size);
  return notifRepo.findByUserOrderByCreatedAtDesc(currentUser, pageable);
  }
  public long getUnreadCount(user currentUser) {
  return notifRepo.countByUserAndIsReadFalse(currentUser);
  }
  public void markAllAsRead(user currentUser) {
  notifRepo.markAllAsRead(currentUser);
  }
}