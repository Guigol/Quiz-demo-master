package demo.quiz.dtos;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Setter
@Getter
@Data
public class SubmitQuizRequest {

    private Map<Long, List<Long>> answers; // questionId -> answerIds

}
