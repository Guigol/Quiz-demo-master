package demo.quiz.dtos;

import java.util.Map;

public record QuizResultDTO(
        int score,
        int total,
        Map<Long, Integer> detailPerQuestion // <questionId, points obtenus>
      ) {}


