package demo.quiz.dtos;

import java.util.List;

public record QuizDTO(
        Long id,
        Long sessionId,
        String title,
        Integer timeLimit,
        List<QuestionDTO> questions
) {}

