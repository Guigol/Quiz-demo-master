package demo.quiz.repositories;

import demo.quiz.entities.QuizSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizSessionRepository
        extends JpaRepository<QuizSession, Long> {
}

