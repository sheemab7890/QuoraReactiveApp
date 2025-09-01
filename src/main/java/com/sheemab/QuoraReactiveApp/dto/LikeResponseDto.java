package com.sheemab.QuoraReactiveApp.dto;

import com.sheemab.QuoraReactiveApp.Enums.Type;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LikeResponseDto {
    private String id;

    private String targetId; // ID of the question or answer being liked

    private Type likeType; // Enum to distinguish between QUESTION and ANSWER

    private boolean isLike; // true for like, false for dislike

    private LocalDateTime createdAt;
}
