package com.papros.rxjs_challenges.repository;

import com.papros.rxjs_challenges.model.Challenge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChallengeRepository extends JpaRepository<Challenge, Long> {
    List<Challenge> findByAuthorId(Long authorId);
}
