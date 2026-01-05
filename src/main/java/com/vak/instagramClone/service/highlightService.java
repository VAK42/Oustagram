package com.vak.instagramClone.service;
import com.vak.instagramClone.model.highlight;
import com.vak.instagramClone.model.story;
import com.vak.instagramClone.model.user;
import com.vak.instagramClone.repository.highlightRepository;
import com.vak.instagramClone.repository.storyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
public class highlightService {
  private final highlightRepository highlightRepo;
  private final storyRepository storyRepo;
  public highlightService(highlightRepository highlightRepo, storyRepository storyRepo) {
  this.highlightRepo = highlightRepo;
  this.storyRepo = storyRepo;
  }
  public highlight create(user author, String title, String coverImage) {
  highlight newHighlight = new highlight(author, title);
  newHighlight.setCoverImage(coverImage);
  return highlightRepo.save(newHighlight);
  }
  public Optional<highlight> findById(Long id) {
  return highlightRepo.findById(id);
  }
  public List<highlight> getHighlightsByUser(user author) {
  return highlightRepo.findByUserOrderByCreatedAtDesc(author);
  }
  public void addStoryToHighlight(highlight targetHighlight, story targetStory) {
  targetStory.setHighlight(targetHighlight);
  storyRepo.save(targetStory);
  }
  public void delete(highlight highlightToDelete) {
  highlightRepo.delete(highlightToDelete);
  }
  public highlight save(highlight h) {
  return highlightRepo.save(h);
  }
}