package com.papros.rxjs_challenges.service;

import com.papros.rxjs_challenges.dto.response.ChallengeResponse;
import com.papros.rxjs_challenges.exception.ChallengeNotFoundException;
import com.papros.rxjs_challenges.model.Challenge;
import com.papros.rxjs_challenges.model.User;
import com.papros.rxjs_challenges.repository.ChallengeRepository;
import com.papros.rxjs_challenges.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChallengeServiceTest {

    @Mock
    private ChallengeRepository challengeRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ChallengeService challengeService;

    @Test
    void getById_shouldReturnChallenge_whenExists() {
        // given
        User author = User.builder().id(1L).nickname("testuser").build();
        Challenge challenge = Challenge.builder()
                .id(1L)
                .title("Test challenge")
                .mode("pick-operator")
                .data("{}")
                .author(author)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        when(challengeRepository.findById(1L)).thenReturn(Optional.of(challenge));

        // when
        ChallengeResponse response = challengeService.getById(1L);

        // then
        assertThat(response.getTitle()).isEqualTo("Test challenge");
        assertThat(response.getAuthorNickname()).isEqualTo("testuser");
    }

    @Test
    void getById_shouldThrow_whenNotExists() {
        when(challengeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ChallengeNotFoundException.class,
                () -> challengeService.getById(99L));
    }
}
