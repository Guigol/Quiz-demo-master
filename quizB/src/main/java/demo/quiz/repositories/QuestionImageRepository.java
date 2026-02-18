package demo.quiz.repositories;

import demo.quiz.entities.QuestionImage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionImageRepository extends JpaRepository<QuestionImage, Long> {
}
