import { useEffect, useState } from "react";
import Navbar from "../components/Navbar";
import Footer from "../components/Footer";
import { getGlobalLeaderboard } from "../services/quizService";
import goldNote from "../assets/goldMusicalNote.png";
import leftImg from "../assets/winCards.png";
import rightImg from "../assets/winCards.png";

interface Row {
  userId: number;
  username: string;
  totalScore: number;
}

export default function GlobalLeaderboardPage() {
  const [rows, setRows] = useState<Row[]>([]);
  const [error, setError] = useState("");

  useEffect(() => {
    getGlobalLeaderboard()
      .then(setRows)
      .catch(() => setError("Impossible de charger le classement"));
  }, []);

  return (
    <div className="min-h-screen flex flex-col bg-[#a0979b]">
      <Navbar />

      <main className="flex-grow p-4 md:p-6 max-w-2xl mx-auto relative mt-2 md:mt-6">

        {/* IMG */}
       <img
          src={leftImg}
          alt="left"
          className="hidden md:block absolute left-[-220px] top-[35%] lg:top-[42%] -translate-y-1/2 w-32 lg:w-40"
        />

        <img
          src={rightImg}
          alt="right"
          className="hidden md:block absolute right-[-220px] top-[35%] lg:top-[42%] -translate-y-1/2 w-32 lg:w-40"
        />


        {/* CENTERED GOLD NOTE */}
        <div className="flex justify-center gap-2 md:gap-3 mb-1 md:mb-2 mt-0 md:mt-2">
          <img src={goldNote} alt="note" className="w-10 h-10 animate-[bounce_2s_ease-in-out_infinite] md:w-14 md:h-14" />
          <img src={goldNote} alt="note" className="w-10 h-10 animate-pulse md:w-14 md:h-14" />
          <img src={goldNote} alt="note" className="w-10 h-10 animate-[float_3s_ease-in-out_infinite] md:w-14 md:h-14" />
        </div>


        <h1 className="mt-10 text-3xl font-lobster font-bold mb-6 text-center">
          Classement général 
        </h1>

        {error && <p className="text-red-500 mb-4">{error}</p>}

        <table className="w-full border-collapse">
          <thead>
            <tr className="border-b">
              <th className="text-left py-2">#</th>
              <th className="text-left py-2">Joueur</th>
              <th className="text-right py-2">Score total</th>
            </tr>
          </thead>
          <tbody>
            {rows.map((r, i) => (
              <tr key={r.userId} className="border-b">
                <td className="py-2">{i + 1}</td>
                <td className="py-2">{r.username}</td>
                <td className="py-2 text-right font-bold">
                  {r.totalScore}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </main>

      <Footer />
    </div>
  );
}
