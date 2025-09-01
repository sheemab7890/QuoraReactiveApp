package com.sheemab.QuoraReactiveApp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LikeRequestDto {

    private String targetId;

    private String userId;

    private String targetType; // "QUESTION" or "ANSWER"

    private boolean isLike; // true for like, false for unlike
}
