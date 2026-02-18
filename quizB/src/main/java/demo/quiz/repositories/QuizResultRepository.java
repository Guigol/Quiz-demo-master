package demo.quiz.repositories;

import demo.quiz.dtos.GlobalLeaderboardDTO;
import demo.quiz.dtos.QuizLeaderboardDTO;
import demo.quiz.entities.QuizResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface QuizResultRepository extends JpaRepository<QuizResult, Long> {

    int countByQuizIdAndUserId(Long quizId, Long userId);
    List<QuizResult> findByQuizIdAndUser_IdOrderBySubmittedAtDesc(
            Long quizId,
            Long userId
    );

    @Query("""
    SELECT new demo.quiz.dtos.QuizLeaderboardDTO(
        u.id,
        u.username,
        MAX(r.score)
    )
    FROM QuizResult r
    JOIN r.user u
    WHERE r.quizId = :quizId
    GROUP BY u.id, u.username
    ORDER BY MAX(r.score) DESC
""")
    List<QuizLeaderboardDTO> findLeaderboardByQuizId(Long quizId);

    @Query("""
    SELECT new demo.quiz.dtos.GlobalLeaderboardDTO(
        u.id,
        u.username,
        SUM(r.score)
    )
    FROM QuizResult r
    JOIN r.user u
    GROUP BY u.id, u.username
    ORDER BY SUM(r.score) DESC
""")
    List<GlobalLeaderboardDTO> findGlobalLeaderboard();

}
