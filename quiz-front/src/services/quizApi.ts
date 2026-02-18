import type { Quiz, QuizResult, QuizLeaderboardRow, QuizHistory } from "../types/quiz";

const API_BASE = "/api/quizzes";;

// START QUIZ WITH A GIVEN USER
export async function startQuiz(
  quizId: number,
  userId: number
): Promise<Quiz> {
  const res = await fetch(`${API_BASE}/${quizId}/start?userId=${userId}`);
  if (!res.ok) throw new Error("Impossible de démarrer le quiz");
  return res.json();
}

// QUIZ SUBMIT AS A USER
export async function submitQuiz(
  quizId: number,
  sessionId: number,
  userId: number,
  answers: Record<number, number[]>
): Promise<QuizResult> {
  const res = await fetch(
    `${API_BASE}/${quizId}/submit?sessionId=${sessionId}&userId=${userId}`,
    {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ answers }),
    }
  );
  if (!res.ok) throw new Error("Erreur lors de la soumission");
  return res.json();
}

// Retrieve leaderboard
export async function getLeaderboard(
  quizId: number
): Promise<QuizLeaderboardRow[]> {
  const res = await fetch(`${API_BASE}/${quizId}/leaderboard`);
  if (!res.ok) throw new Error("Impossible de récupérer le classement");
  return res.json();
}

// Retrieve user's result
export function getQuizResults(
  quizId: number,
  userId: number
): Promise<QuizHistory[]> {
  return fetch(
    `${API_BASE}/${quizId}/results?userId=${userId}`
  ).then(res => res.json());
}
