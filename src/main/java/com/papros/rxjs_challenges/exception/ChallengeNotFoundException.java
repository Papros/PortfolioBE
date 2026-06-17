package com.papros.rxjs_challenges.exception;

public class ChallengeNotFoundException extends RuntimeException {
    public ChallengeNotFoundException(Long id) {
        super("Challenge not found with id: " + id);
    }
}
