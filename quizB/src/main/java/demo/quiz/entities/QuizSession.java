package demo.quiz.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Data
public class QuizSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long quizId;
    private Instant startTime;
    private Instant endTime;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
