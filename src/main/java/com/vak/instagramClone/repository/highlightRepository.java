package com.vak.instagramClone.repository;
import com.vak.instagramClone.model.highlight;
import com.vak.instagramClone.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface highlightRepository extends JpaRepository<highlight, Long> {
  List<highlight> findByUserOrderByCreatedAtDesc(user user);
}