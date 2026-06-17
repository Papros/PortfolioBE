package com.papros.rxjs_challenges.service;

import com.papros.rxjs_challenges.dto.request.CreateChallengeRequest;
import com.papros.rxjs_challenges.dto.response.ChallengeResponse;
import com.papros.rxjs_challenges.exception.ChallengeNotFoundException;
import com.papros.rxjs_challenges.exception.UserNotFoundException;
import com.papros.rxjs_challenges.model.Challenge;
import com.papros.rxjs_challenges.model.User;
import com.papros.rxjs_challenges.repository.ChallengeRepository;
import com.papros.rxjs_challenges.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChallengeService {

    private final ChallengeRepository challengeRepository;
    private final UserRepository userRepository;

    @Transactional
    public List<ChallengeResponse> getAll() {
        return challengeRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public ChallengeResponse getById(Long id) {
        Challenge challenge = challengeRepository.findById(id)
                .orElseThrow(() -> new ChallengeNotFoundException(id));
        return toResponse(challenge);
    }

    public ChallengeResponse create(CreateChallengeRequest request, Long authorId) {
        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new UserNotFoundException((authorId)));

        Challenge challenge = Challenge.builder()
                .title(request.getTitle())
                .subtitle(request.getSubtitle())
                .mode(request.getMode())
                .data(request.getData())
                .author(author)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return toResponse(challengeRepository.save(challenge));
    }

    public ChallengeResponse update(Long id, CreateChallengeRequest request) {
        Challenge challenge = challengeRepository.findById(id)
                .orElseThrow(() ->new ChallengeNotFoundException(id));

        challenge.setTitle(request.getTitle());
        challenge.setSubtitle(request.getSubtitle());
        challenge.setMode(request.getMode());
        challenge.setData(request.getData());
        challenge.setUpdatedAt(LocalDateTime.now());

        return toResponse(challengeRepository.save(challenge));
    }

    public void delete(Long id) {
        challengeRepository.deleteById(id);
    }

    private ChallengeResponse toResponse(Challenge challenge) {
        return ChallengeResponse.builder()
                .id(challenge.getId())
                .title(challenge.getTitle())
                .subtitle(challenge.getSubtitle())
                .mode(challenge.getMode())
                .data(challenge.getData())
                .authorNickname(challenge.getAuthor().getNickname())
                .createdAt(challenge.getCreatedAt())
                .updatedAt(challenge.getUpdatedAt())
                .build();
    }
}