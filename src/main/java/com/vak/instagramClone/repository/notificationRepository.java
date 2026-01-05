package com.vak.instagramClone.repository;
import com.vak.instagramClone.model.notification;
import com.vak.instagramClone.model.user;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
@Repository
public interface notificationRepository extends JpaRepository<notification, Long> {
  Page<notification> findByUserOrderByCreatedAtDesc(user user, Pageable pageable);
  long countByUserAndIsReadFalse(user user);
  @Modifying
  @Query("UPDATE notification n SET n.isRead = true WHERE n.user = :user")
  void markAllAsRead(user user);
}