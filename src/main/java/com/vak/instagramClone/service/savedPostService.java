package com.vak.instagramClone.service;
import com.vak.instagramClone.model.post;
import com.vak.instagramClone.model.savedPost;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.repository.savedPostRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
@Transactional
public class savedPostService {
  private final savedPostRepository savedRepo;
  public savedPostService(savedPostRepository savedRepo) {
  this.savedRepo = savedRepo;
  }
  public boolean toggleSave(user currentUser, post targetPost) {
  if (savedRepo.existsByUserAndPost(currentUser, targetPost)) {
    savedRepo.deleteByUserAndPost(currentUser, targetPost);
    return false;
  } else {
    savedPost newSave = new savedPost(currentUser, targetPost);
    savedRepo.save(newSave);
    return true;
  }
  }
  public boolean isSavedByUser(user currentUser, post targetPost) {
  return savedRepo.existsByUserAndPost(currentUser, targetPost);
  }
  public Page<savedPost> getSavedPosts(user currentUser, int page, int size) {
  Pageable pageable = PageRequest.of(page, size);
  return savedRepo.findByUserOrderByCreatedAtDesc(currentUser, pageable);
  }
  public savedPost save(savedPost sp) {
  return savedRepo.save(sp);
  }
}