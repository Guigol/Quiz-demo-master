package demo.quiz.config;

import demo.quiz.entities.*;
import demo.quiz.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class QuizDataLoader implements CommandLineRunner {

    private final QuizRepository quizRepo;
    private final QuestionRepository questionRepo;
    private final AnswerRepository answerRepo;
    private final UserRepository userRepo;
    private final QuestionImageRepository questionImageRepo;

    @Override
    public void run(String... args) {

        // -------------------- DEFAULT USERS --------------------
        if (userRepo.count() == 0) {
            User user1 = new User();
            user1.setUsername("Lulu");
            userRepo.save(user1);

            User user2 = new User();
            user2.setUsername("Coco");
            userRepo.save(user2);

            User user3 = new User();
            user3.setUsername("Mimi");
            userRepo.save(user3);

            System.out.println(
                    "Utilisateurs créés : Lulu (ID=" + user1.getId() +
                            "), Coco (ID=" + user2.getId() +
                            "), Mimi (ID=" + user3.getId() + ")"
            );
        }

        // -------------------- QUIZ --------------------
        Quiz quiz = new Quiz();
        quiz.setTitle("Rock'n'Roll Quiz");
        quizRepo.save(quiz);

        // -------------------- QUESTIONS --------------------

        // Q1
        Question q1 = question(
                "Dans quel(s) groupe(s) a joué Johnny Thunders ?",
                QuestionType.MULTIPLE,
                quiz
        );

        image(q1, "BlackWoman.png");
        image(q1, "MissKool.png");

        answers(q1,
                correct("The Black Cats"),
                wrong("Les New York Toys"),
                correct("Cosa Nostra"),
                correct("The Dead Boys"),
                correct("Heartbreakers")
        );

        // Q2
        Question q2 = question(
                "Quel est le nom du deuxième album des Clashs ?",
                QuestionType.SINGLE,
                quiz
        );

        image(q2, "skinhead.png");
        image(q2, "portee.png");

        answers(q2,
                wrong("London Calling"),
                wrong("Never Mind the Bollocks"),
                correct("Give’em enough rope"),
                wrong("Goat’s Head Soup")
        );

        // Q3
        Question q3 = question(
                "« Killer on the Loose » est une chanson de :",
                QuestionType.SINGLE,
                quiz
        );

        image(q3, "silGuit.png");
        image(q3, "cleDeSol.png");

        answers(q3,
                wrong("Motorhead"),
                correct("Thin Lizzy"),
                wrong("Metallica"),
                wrong("The Stooges")
        );

        // Q4
        Question q4 = question(
                "Quels groupes ont participé au festival d’Altamont en 1969 ?",
                QuestionType.MULTIPLE,
                quiz
        );

        image(q4, "guitarWings.jpg");

        answers(q4,
                correct("Crosby, Stills, Nash and Young"),
                correct("Santana"),
                wrong("Jimi Hendrix"),
                correct("The Rolling Stones"),
                wrong("The Mamas and Papas"),
                wrong("The Grateful Dead")
        );

        // Q5
        Question q5 = question(
                "Qui est Andrew Loog Oldham ?",
                QuestionType.MULTIPLE,
                quiz
        );

        image(q5, "Firebird.png");
        image(q5, "Firebird.png");

        answers(q5,
                wrong("Le batteur des Yardbirds"),
                correct("L’attaché de presse des Beatles"),
                wrong("Un rock critique influent"),
                correct("Le manager des Rolling Stones")
        );

        // Q6
        Question q6 = question(
                "Qui a payé la caution de Sid Vicious ?",
                QuestionType.SINGLE,
                quiz
        );

        image(q6, "musicGroup.png");
        image(q6, "DrumsSilh.png");

        answers(q6,
                wrong("Ron Asheton"),
                wrong("William Burroughs"),
                wrong("Malcolm McLaren"),
                correct("Mick Jagger"),
                wrong("Glen Matlock")
        );

        // Q7
        Question q7 = question(
                "Les paroles : « He’s never early, He’s always late… Sometimes you learn that you always got to wait…» figurent dans quelle chanson ?",
                QuestionType.SINGLE,
                quiz
        );

        image(q7, "guitarnoir.png");
        image(q7, "cleDeSol3.png");

        answers(q7,
                wrong("Old Man – Neil Young"),
                correct("Waiting for My Man – Lou Reed"),
                wrong("Tea for the Tillerman – Cat Stevens"),
                wrong("Rape Me – Nirvana")
        );

        // Q8
        Question q8 = question(
                "David Bowie a collaboré avec :",
                QuestionType.MULTIPLE,
                quiz
        );

        image(q8, "GuitarMarron.png");

        answers(q8,
                correct("Brian Eno"),
                correct("Trent Reznor"),
                correct("Iggy Pop"),
                correct("Arcade Fire"),
                correct("Giorgio Moroder"),
                correct("Lou Reed"),
                correct("Marc Bolan")
        );

        // Q9
        Question q9 = question(
                "En quelle année est sorti l'album \"Horses\" de Patti Smith ?",
                QuestionType.SINGLE,
                quiz
        );

        image(q9, "PoleDanse.png");

        answers(q9,
                wrong("1974"),
                correct("1975"),
                wrong("1976"),
                wrong("1977")
        );
    }

    // -------------------- HELPERS --------------------

    private Question question(String label, QuestionType type, Quiz quiz) {
        Question q = new Question();
        q.setLabel(label);
        q.setType(type);
        q.setQuiz(quiz);
        return questionRepo.save(q);
    }

    private void image(Question question, String filename) {
        QuestionImage img = new QuestionImage();
        img.setFilename(filename);
        img.setQuestion(question);
        questionImageRepo.save(img);
    }

    private void answers(Question q, Answer... answers) {
        for (Answer a : answers) {
            a.setQuestion(q);
            answerRepo.save(a);
        }
    }

    private Answer correct(String label) {
        Answer a = new Answer();
        a.setLabel(label);
        a.setCorrect(true);
        return a;
    }

    private Answer wrong(String label) {
        Answer a = new Answer();
        a.setLabel(label);
        a.setCorrect(false);
        return a;
    }
}
