package demo.quiz.controllers;

import demo.quiz.dtos.*;
import demo.quiz.entities.QuizSession;
import demo.quiz.services.QuizService;
import demo.quiz.services.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;


    @GetMapping("/{id}/questions")
    public QuizDTO getFullQuiz(@PathVariable Long id) {
        return quizService.getFullQuiz(id);
    }


    // Start quiz
    @GetMapping("/{id}/start")
    public QuizDTO start(
            @PathVariable Long id,
            @RequestParam Long userId
    ) {
        return quizService.startQuiz(id, userId);
    }

    // SUBMIT
    @PostMapping("/{id}/submit")
    public QuizResultDTO submit(
            @PathVariable Long id,
            @RequestParam Long sessionId,
            @RequestParam Long userId,
            @RequestBody SubmitQuizRequest request
    ) {
        return quizService.submit(id, sessionId, userId, request.getAnswers());
    }

    // LEADERBOARD BY QUIZ_ID
    @GetMapping("/{id}/leaderboard")
    public List<QuizLeaderboardDTO> leaderboard(@PathVariable Long id) {
        return quizService.getLeaderboard(id);
    }

    // RESULT
    @GetMapping("/{id}/results")
    public List<QuizResultHistoryDTO> results(
            @PathVariable Long id,
            @RequestParam Long userId
    ) {
        return quizService.getResults(id, userId);
    }

    // LEADERBOARD TO LIST
    @GetMapping("/leaderboard/global")
    public List<GlobalLeaderboardDTO> globalLeaderboard() {
        return quizService.getGlobalLeaderboard();
    }
}


