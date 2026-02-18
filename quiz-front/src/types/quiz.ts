export type QuestionType = "SINGLE" | "MULTIPLE";

export interface Answer {
  id: number;
  label: string;
}

export interface Question {
  id: number;
  label: string;
  type: QuestionType;
  answers: Answer[];
  images : string[];
}

export interface Quiz {
  id: number;
  title: string;
  timeLimit: number; // en secondes
  sessionId: number;
  questions: Question[];
}

export interface QuestionResult {
  questionId: number;
  selectedChoiceIds: number[];
  correctChoiceIds: number[];
  score: number;
}

export interface QuizResult {
  score: number;
  total: number;
  detailPerQuestion?: Record<number, number>;
}

export interface QuizLeaderboardRow {
  userId: number;
  username: string;
  score: number;
}

export interface QuizHistory {
  id: number;
  score: number;
  total: number;
  submittedAt: string;
  attempt: number;
}
