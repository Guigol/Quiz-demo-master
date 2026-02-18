import { useState, useEffect } from "react";
import { useNavigate, useParams, useSearchParams } from "react-router-dom";
import Navbar from "../components/Navbar";
import Footer from "../components/Footer";
import { startQuiz, submitQuiz } from "../services/quizService";
import type { Quiz, Question, QuizResult } from "../types/quiz";
import leftImg from "../assets/violins.png";
import rightImg from "../assets/violins.png";

export default function QuizPage() {
  const { id } = useParams(); // quizId
  const [searchParams] = useSearchParams();
  const userId = Number(searchParams.get("userId"));

  const navigate = useNavigate();
  const [quiz, setQuiz] = useState<Quiz | null>(null);
  const [currentIndex, setCurrentIndex] = useState(0);
  const [answers, setAnswers] = useState<Record<number, number[]>>({});
  const [timeLeft, setTimeLeft] = useState<number>(0);
  const [finished, setFinished] = useState(false);
  const [result, setResult] = useState<QuizResult | null>(null);
  const [submitError, setSubmitError] = useState<string | null>(null);

  // QUIZ START
  useEffect(() => {
    if (!id || !userId) return;
    startQuiz(Number(id), userId)
      .then((q) => {
        setQuiz(q);
        setTimeLeft(q.timeLimit);
      })
      .catch((err) => {
        console.error(err);
        alert("Impossible de démarrer le quiz");
        navigate("/");
      });
  }, [id, userId]);

  // ▶️ Timer
  useEffect(() => {
    if (timeLeft <= 0 || finished) return;
    const timer = setInterval(() => setTimeLeft((t) => t - 1), 1000);
    return () => clearInterval(timer);
  }, [timeLeft, finished]);

 if (!quiz || !quiz.questions || quiz.questions.length === 0) {
  return <div>Chargement du quiz…</div>;
}


  /* =========================
     SCREEN RESULT
     ========================= */
  if (finished && result)
    return (
      <div className="min-h-screen flex flex-col bg-[#a0979b]">
        <Navbar />
        <main className="flex-grow flex items-center justify-center p-6 relative">
          {/* LEFT IMG */}
          <img
            src={leftImg}
            alt="left decoration"
            className="hidden md:block absolute left-40 w-40 animate-[fadeInLeft_0.8s_ease-out]"
          />

          {/* Contenu résultat */}
          <div className="flex flex-col items-center">
            <h2 className="font-lobster text-2xl font-bold mb-4">
              Quiz terminé !
            </h2>
            <p>
              Score : {result.score} / {result.total}
            </p>
            {result.detailPerQuestion && (
              <ul className="mb-4">
                {Object.entries(result.detailPerQuestion ?? {}).map(
                  ([qid, pts]) => (
                    <li key={qid}>
                      Question {qid} : {pts} pts
                    </li>
                  )
                )}
              </ul>
            )}
            <button
              className="mt-4 px-6 py-2 bg-[#b00101] font-lobster text-white rounded hover:bg-[#6f0c0c]"
              onClick={() => navigate("/")}
            >
              Retour à l'accueil
            </button>
          </div>

          {/* RIGHT IMG */}
          <img
            src={rightImg}
            alt="deco"
            className="hidden md:block absolute right-40 w-40 animate-[fadeInRight_0.8s_ease-out]"
          />
        </main>
        <Footer />
      </div>
    );

  /* =========================
     QUESTIONS
     ========================= */
  const question: Question = quiz.questions[currentIndex];

  const handleAnswerChange = (answerId: number, checked: boolean) => {
    setAnswers((prev) => {
      const prevSelected = prev[question.id] || [];
      let newSelected: number[];
      if (question.type === "SINGLE") {
        newSelected = [answerId];
      } else {
        if (checked) {
          newSelected = [...prevSelected, answerId];
        } else {
          newSelected = prevSelected.filter((id) => id !== answerId);
        }
      }
      return { ...prev, [question.id]: newSelected };
    });
  };

  const handleNext = () => {
    if (currentIndex < quiz.questions.length - 1) {
      setCurrentIndex(currentIndex + 1);
    } else {
      submitQuiz(Number(id), quiz.sessionId, userId, answers)
        .then((res) => {
          setResult(res);
          setFinished(true);
        })
        .catch((err) => {
          console.error(err);
          setSubmitError("⏰ Le quiz a expiré. Votre temps est écoulé.");
        });
    }
  };

  return (
    <div className="bg-[#a0979b] min-h-screen flex flex-col">
      <Navbar />
      <main className="flex-grow flex flex-col items-center justify-center p-6">
        <div className="mb-4">
          <span className="font-bold">Temps restant : </span>
          {Math.floor(timeLeft / 60).toString().padStart(2, "0")}:
          {(timeLeft % 60).toString().padStart(2, "0")}
        </div>

        <h2 className="text-xl font-bold mb-2">
          Question {currentIndex + 1} / {quiz.questions.length}
        </h2>

        <p className="mb-4">{question.label}</p>

        <div className="flex items-start gap-2 md:gap-6 mb-6">
          {question.images?.[0] && (
            <img
              key={`left-${question.id}`}
              src={`${question.images[0]}`}
              alt="left"
              className="hidden md:block w-40 object-contain animate-[fadeInLeft_0.4s_ease-out]"
            />
          )}

          <div className="flex flex-col">
            {question.answers.map((a) => (
              <label key={a.id} className="mb-2 flex items-center">
                <input
                  type={question.type === "SINGLE" ? "radio" : "checkbox"}
                  name={`question-${question.id}`}
                  value={a.id}
                  checked={answers[question.id]?.includes(a.id) || false}
                  onChange={(e) =>
                    handleAnswerChange(a.id, e.currentTarget.checked)
                  }
                  className="mr-2 accent-[#b00101]"
                />
                {a.label}
              </label>
            ))}
          </div>

          {question.images?.[1] && (
            <img
              key={`right-${question.id}`}
              src={`${question.images[1]}`}
              alt="right"
              className="hidden md:block w-40 object-contain animate-[fadeInRight_0.4s_ease-out]"
            />
          )}
        </div>

        {submitError && (
          <div className="mb-4 px-6 py-3 border border-red-700 bg-red-100 text-red-800 rounded font-lobster text-center font-semibold">
            {submitError}
          </div>
        )}

        <button
          className="px-6 py-2 font-lobster bg-[#b00101] text-white rounded hover:bg-[#6f0c0c]"
          onClick={handleNext}
        >
          {currentIndex < quiz.questions.length - 1
            ? "Suivant"
            : "Valider le quiz"}
        </button>
      </main>
      <Footer />
    </div>
  );
}