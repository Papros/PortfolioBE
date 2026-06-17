package com.papros.rxjs_challenges.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateChallengeRequest {

    @NotBlank
    private String title;

    private String subtitle;

    @NotBlank
    private String mode;

    @NotBlank
    private String data;
}
