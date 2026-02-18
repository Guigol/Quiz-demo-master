import type { Quiz, QuizResult } from "../types/quiz";
import axios from "axios";

const API_BASE = "/api/quizzes";

// Start quiz with user's id
export async function startQuiz(quizId: number, userId: number): Promise<Quiz> {
  const res = await axios.get(`${API_BASE}/${quizId}/start`, { params: { userId } });
  return res.data;
}

// Submit quiz
export async function submitQuiz(
  quizId: number,
  sessionId: number,
  userId: number,
  answers: Record<number, number[]>
): Promise<QuizResult> {
  const res = await axios.post(
    `${API_BASE}/${quizId}/submit`,
    { answers },
    { params: { sessionId, userId } }
  );
  return res.data;
}

export interface GlobalLeaderboardRow {
  userId: number;
  username: string;
  totalScore: number;
}

export async function getGlobalLeaderboard(): Promise<GlobalLeaderboardRow[]> {
  const res = await fetch(`${API_BASE}/leaderboard/global`);
  if (!res.ok) throw new Error("Erreur leaderboard global");
  return res.json();
}
