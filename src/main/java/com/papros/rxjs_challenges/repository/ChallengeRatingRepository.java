package com.papros.rxjs_challenges.repository;

import com.papros.rxjs_challenges.model.ChallengeRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface ChallengeRatingRepository extends JpaRepository<ChallengeRating, Long> {
    Optional<ChallengeRating> findByChallengeIdAndUserId(Long challengeId, Long userId);
    List<ChallengeRating> findByChallengeId(Long challengeId);
}
