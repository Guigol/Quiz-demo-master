package demo.quiz.dtos;

public record GlobalLeaderboardDTO(
        Long userId,
        String username,
        Long totalScore
) {}

