package demo.quiz.services;

import demo.quiz.entities.QuizSession;
import demo.quiz.repositories.QuizSessionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@Transactional
@RequiredArgsConstructor
public class SessionService {

    private final QuizSessionRepository sessionRepo;

    public QuizSession getQuizSession(Long sessionId) {
        return sessionRepo.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));
    }

    public void validateSession(Long sessionId) {
        QuizSession session = getQuizSession(sessionId);
        if (Instant.now().isAfter(session.getEndTime())) {
            throw new RuntimeException("Session expired");
        }
    }
}

