package demo.quiz.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter @Setter
public class QuizResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long quizId;
    private Long sessionId;

    private int score;
    private int total;

    private Instant submittedAt;

    private int attempt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}
