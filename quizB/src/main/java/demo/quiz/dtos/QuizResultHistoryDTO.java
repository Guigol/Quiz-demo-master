package demo.quiz.dtos;

import java.time.Instant;

public record QuizResultHistoryDTO(
        Long id,
        int score,
        int total,
        Instant submittedAt,
        int attempt
) {}

