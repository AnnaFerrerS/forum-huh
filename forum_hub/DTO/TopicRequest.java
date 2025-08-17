package com.alura.forum_hub.DTO;

import jakarta.validation.constraints.NotBlank;

public record TopicRequest(
        @NotBlank(message = "O título é obrigatório")
        String title,

        @NotBlank(message = "O conteúdo é obrigatório")
        String content,

        @NotBlank(message = "O autor é obrigatório")
        String author
) {}