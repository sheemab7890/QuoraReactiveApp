package com.sheemab.QuoraReactiveApp.models;

import com.sheemab.QuoraReactiveApp.Enums.Type;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Document(collection = "likes")
public class Likes {

    @Id
    private String id;

    private String targetId; // ID of the question or answer being liked

// USED IN JPA   @Enumerated(EnumType.STRING) Store enum as string in DB instead of ordinal(number)
    private Type likeType; // Enum to distinguish between QUESTION and ANSWER

    private boolean isLike; // true for like, false for dislike

    @CreatedDate
    private LocalDateTime createdAt;
}
