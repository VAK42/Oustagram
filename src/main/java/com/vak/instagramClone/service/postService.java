package com.vak.instagramClone.service;
import com.vak.instagramClone.model.post;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.repository.postRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class postService {
  private final postRepository postRepo;
  public postService(postRepository postRepo) {
  this.postRepo = postRepo;
  }
  public post create(user author, String imageUrl, String caption, String location) {
  post newPost = new post(author, imageUrl, caption);
  newPost.setLocation(location);
  return postRepo.save(newPost);
  }
  public Optional<post> findById(Long id) {
  return postRepo.findById(id);
  }
  public List<post> findByUser(user author) {
  return postRepo.findByUserOrderByCreatedAtDesc(author);
  }
  public Page<post> getFeed(Long userId, int page, int size) {
  Pageable pageable = PageRequest.of(page, size);
  return postRepo.findFeedPosts(userId, pageable);
  }
  public Page<post> getExplorePosts(int page, int size) {
  Pageable pageable = PageRequest.of(page, size);
  return postRepo.findExplorePosts(pageable);
  }
  public Page<post> getRandomPosts(Long userId, int page, int size) {
  Pageable pageable = PageRequest.of(page, size);
  return postRepo.findRandomPosts(userId, pageable);
  }
  public post update(post existingPost, String caption, String location) {
  existingPost.setCaption(caption);
  existingPost.setLocation(location);
  return postRepo.save(existingPost);
  }
  public void delete(post postToDelete) {
  postRepo.delete(postToDelete);
  }
  public long countByUser(user author) {
  return postRepo.countByUser(author);
  }
  public post save(post p) {
  return postRepo.save(p);
  }
  public List<post> findAll() {
  return postRepo.findAll();
  }
}