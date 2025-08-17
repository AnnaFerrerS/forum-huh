package com.alura.forum_hub.DTO;

import java.time.LocalDateTime;

public record TopicResponse(
        Long id,
        String title,
        String content,
        String author,
        LocalDateTime createdAt
) {}
