package demo.quiz.mapper;

import demo.quiz.dtos.AnswerDTO;
import demo.quiz.dtos.QuestionDTO;
import demo.quiz.dtos.QuizDTO;
import demo.quiz.entities.Question;
import demo.quiz.entities.Quiz;
import demo.quiz.entities.QuestionImage;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class QuizMapper {

    public QuizDTO toQuestionDTO(Quiz quiz, Long sessionId) {
        List<QuestionDTO> questions = quiz.getQuestions().stream()
                .map(this::toQuestionDTO)
                .toList();

        return new QuizDTO(
                quiz.getId(),
                sessionId,
                quiz.getTitle(),
                quiz.getTimeLimit(),
                questions
        );
    }

    public QuestionDTO toQuestionDTO(Question question) {
        // Retrieve images with the path
        List<String> images = question.getImages().stream()
                .map(QuestionImage::getFilename)
                .map(filename -> "/images/" + filename)
                .toList();

        return new QuestionDTO(
                question.getId(),
                question.getLabel(),
                question.getType(),
                question.getAnswers().stream()
                        .map(a -> new AnswerDTO(a.getId(), a.getLabel()))
                        .toList(),
                images
        );
    }

}
