import { BrowserRouter, Routes, Route } from "react-router-dom";
import HomePage from "./pages/HomePage";
import QuizPage from "./pages/QuizPage";
import GlobalLeaderboardPage from "./pages/GlobalLeaderboardPage";

export default function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<HomePage />} />
        <Route path="/quiz/:id" element={<QuizPage />} />
        <Route path="/leaderboard" element={<GlobalLeaderboardPage />} />
      </Routes>
    </BrowserRouter>
  );
}