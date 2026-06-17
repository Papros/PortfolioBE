package com.papros.rxjs_challenges.controller;

import com.papros.rxjs_challenges.dto.request.CreateChallengeRequest;
import com.papros.rxjs_challenges.dto.response.ChallengeResponse;
import com.papros.rxjs_challenges.service.ChallengeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/challenges")
@RequiredArgsConstructor
public class ChallengeController {

    private final ChallengeService challengeService;

    @GetMapping
    public List<ChallengeResponse> getAll() {
        return challengeService.getAll();
    }

    @GetMapping("/{id}")
    public ChallengeResponse getById(@PathVariable Long id) {
        return challengeService.getById(id);
    }

    @PostMapping
    public ResponseEntity<ChallengeResponse> create(@RequestBody @Valid CreateChallengeRequest request) {
        // authorId na razie hardcodowany, zastąpimy gdy będzie OAuth
        ChallengeResponse response = challengeService.create(request, 1L);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ChallengeResponse update(@PathVariable Long id, @RequestBody @Valid CreateChallengeRequest request) {
        return challengeService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        challengeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
