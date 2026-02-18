package demo.quiz.dtos;

import demo.quiz.entities.QuestionType;


import java.util.List;


public record QuestionDTO(
        Long id,
        String label,
        QuestionType type,
        List<AnswerDTO> answers,
        List<String> images
) {}

