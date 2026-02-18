package demo.quiz.dtos;

public record QuizLeaderboardDTO(
        Long userId,
        String username,
        int bestScore
) {}

