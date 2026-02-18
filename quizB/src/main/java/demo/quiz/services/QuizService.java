package demo.quiz.services;

import demo.quiz.entities.*;
import demo.quiz.dtos.*;
import demo.quiz.mapper.QuizMapper;
import demo.quiz.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepo;
    private final QuizSessionRepository sessionRepo;
    private final QuizResultRepository resultRepo;
    private final UserRepository userRepo;
    private final QuizMapper mapper;


    // ===============================
    // GET FULL QUIZ
    // ===============================
    public QuizDTO getFullQuiz(Long quizId) {
        Quiz quiz = quizRepo.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz introuvable"));

        List<QuestionDTO> questions = quiz.getQuestions().stream()
                .map(q -> new QuestionDTO(
                        q.getId(),
                        q.getLabel(),
                        q.getType(),
                        q.getAnswers().stream()
                                .map(a -> new AnswerDTO(a.getId(), a.getLabel()))
                                .toList(),
                        q.getImages().stream()
                                .map(images -> "/images/" + images.getFilename())
                                .toList()
                ))
                .toList();

        return new QuizDTO(
                quiz.getId(),
                null, // sessionId = null if not started
                quiz.getTitle(),
                quiz.getTimeLimit(),
                questions
        );
    }



    // ===============================
    // START QUIZ
    // ===============================
    public QuizDTO startQuiz(Long quizId, Long userId) {

        Quiz quiz = quizRepo.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        int timeLimit = Optional.ofNullable(quiz.getTimeLimit()).orElse(60);

        QuizSession session = new QuizSession();
        session.setQuizId(quizId);
        session.setUser(user);            // 🔹 lien avec l’utilisateur
        session.setStartTime(Instant.now());
        session.setEndTime(Instant.now().plusSeconds(timeLimit));

        sessionRepo.save(session);

        return mapper.toQuestionDTO(quiz, session.getId());
    }

    // ===============================
    // LOAD QUESTIONS (1 PAGE / QUESTION)
    // ===============================
    public List<QuestionDTO> getQuestions(Long quizId) {

        Quiz quiz = quizRepo.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        return quiz.getQuestions().stream()
                .map(mapper::toQuestionDTO)
                .toList();
    }

        // ===============================
        // SUBMIT QUIZ (NORMALIZED SCORING)
        // ===============================
            public QuizResultDTO submit(
                    Long quizId,
                    Long sessionId,
                    Long userId,
                    Map<Long, List<Long>> answers
            ) {
                QuizSession session = sessionRepo.findById(sessionId)
                        .orElseThrow(() -> new RuntimeException("Session not found"));

                if (Instant.now().isAfter(session.getEndTime())) {
                    throw new RuntimeException("Quiz expired");
                }

                Quiz quiz = quizRepo.findById(quizId)
                        .orElseThrow(() -> new RuntimeException("Quiz not found"));

                User user = userRepo.findById(userId)
                        .orElseThrow(() -> new RuntimeException("User not found"));

                int totalScore = 0;

                // Exact marking scheme per question
                Map<Long, Integer> pointsPerQuestion = Map.of(
                        quiz.getQuestions().get(0).getId(), 4,
                        quiz.getQuestions().get(1).getId(), 1,
                        quiz.getQuestions().get(2).getId(), 1,
                        quiz.getQuestions().get(3).getId(), 3,
                        quiz.getQuestions().get(4).getId(), 2,
                        quiz.getQuestions().get(5).getId(), 1,
                        quiz.getQuestions().get(6).getId(), 1,
                        quiz.getQuestions().get(7).getId(), 7
                );

                int totalMax = pointsPerQuestion.values().stream().mapToInt(Integer::intValue).sum();

                // Detail per question
                Map<Long, Integer> detailPerQuestion = new HashMap<>();

                for (Question q : quiz.getQuestions()) {
                    List<Long> selectedIds = answers.getOrDefault(q.getId(), List.of());

                    // Validation
                    boolean valid = selectedIds.stream()
                            .allMatch(id -> q.getAnswers().stream().anyMatch(a -> a.getId().equals(id)));
                    if (!valid) {
                        throw new RuntimeException("Invalid answer for question " + q.getId());
                    }

                    int questionScore = 0;

                    // Count each correct box checked = +1 point
                    for (Answer a : q.getAnswers()) {
                        if (a.isCorrect() && selectedIds.contains(a.getId())) {
                            questionScore += 1;
                        }
                    }

                    detailPerQuestion.put(q.getId(), questionScore);
                    totalScore += questionScore;
                }

                // SAVE RESULT
                QuizResult result = new QuizResult();
                result.setQuizId(quizId);
                result.setSessionId(sessionId);
                result.setUser(user);
                result.setScore(totalScore);
                result.setTotal(totalMax);
                result.setSubmittedAt(Instant.now());

                int attempt = resultRepo.countByQuizIdAndUserId(quizId, userId) + 1;
                result.setAttempt(attempt);

                resultRepo.save(result);

                // Return result with details per question
                return new QuizResultDTO(totalScore, totalMax, detailPerQuestion);
            }
    // ===============================
    // HISTORY
    // ===============================
    public List<QuizResultHistoryDTO> getResults(
            Long quizId,
            Long userId
    ) {
        return resultRepo
                .findByQuizIdAndUser_IdOrderBySubmittedAtDesc(quizId, userId)
                .stream()
                .map(r -> new QuizResultHistoryDTO(
                        r.getId(),
                        r.getScore(),
                        r.getTotal(),
                        r.getSubmittedAt(),
                        r.getAttempt()
                ))
                .toList();
    }

    // ===============================
    // LEADERBOARD
    // ===============================
    public List<QuizLeaderboardDTO> getLeaderboard(Long quizId) {
        return resultRepo.findLeaderboardByQuizId(quizId);
    }

    public List<GlobalLeaderboardDTO> getGlobalLeaderboard() {
        return resultRepo.findGlobalLeaderboard();
    }

}
