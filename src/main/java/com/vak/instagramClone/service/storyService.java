package com.vak.instagramClone.service;
import com.vak.instagramClone.model.story;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.repository.storyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class storyService {
  private final storyRepository storyRepo;
  public storyService(storyRepository storyRepo) {
  this.storyRepo = storyRepo;
  }
  public story create(user author, String imageUrl) {
  story newStory = new story(author, imageUrl);
  return storyRepo.save(newStory);
  }
  public Optional<story> findById(Long id) {
  return storyRepo.findById(id);
  }
  public List<story> getActiveStoriesByUser(user author) {
  return storyRepo.findActiveByUser(author, LocalDateTime.now());
  }
  public List<user> getUsersWithActiveStories(Long userId) {
  return storyRepo.findUsersWithActiveStories(userId, LocalDateTime.now());
  }
  public List<story> getFeedStories(Long userId) {
  return storyRepo.findFeedStories(userId, LocalDateTime.now());
  }
  public boolean hasActiveStory(user author) {
  return !storyRepo.findActiveByUser(author, LocalDateTime.now()).isEmpty();
  }
  public void delete(story storyToDelete) {
  storyRepo.delete(storyToDelete);
  }
  public story save(story s) {
  return storyRepo.save(s);
  }
}