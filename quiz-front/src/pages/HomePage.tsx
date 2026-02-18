import { useState } from "react";
import { useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import Footer from "../components/Footer";
import vinyl from "../assets/vinylrecord.png";
import hommeGuitarre from "../assets/hommeGuitarre.gif"

interface User {
  id: number;
  username: string;
}

export default function HomePage() {
  const users: User[] = [
    { id: 1, username: "Lulu" },
    { id: 2, username: "Coco" },
    { id: 3, username: "Mimi" },
  ];

  const [selectedUser, setSelectedUser] = useState<string>("");
  const navigate = useNavigate();
  const [error, setError] = useState<string>("");


  const handleStartQuiz = () => {
  if (!selectedUser) {
    setError("Veuillez sélectionner un utilisateur !");
    return;
  }
  setError("");
  navigate(`/quiz/1?userId=${Number(selectedUser)}`);
};


  return (
    <div className="min-h-screen flex flex-col bg-[#a0979b]">
      <Navbar />

      <main className="flex-grow flex flex-col items-center md:mb-0">
        {/* TITLE */}
        <h1 className="text-4xl font-bold font-lobster text-center mt-12">
          Quiz Rock'n'Roll, tenez-vous prêt...
        </h1>

        {/* VERTICALLY CENTERED ZONE */}
        <div className="flex-grow flex flex-col justify-center mt-20">
          {/* HORIZONTAL LINE */}
         <div className="flex flex-col md:flex-row items-center gap-8 md:gap-20 ">
            {/* LEFT IMG */}
              <img
                src={vinyl}
                alt="left"
                className="md:mb-0 w-32 h-32 md:w-48 md:h-48 animate-spin hover:scale-110 transition-transform"
              />

            {/* CENTRAL BLOCK */}
            <div className="flex flex-col items-center gap-6">
              <div className="flex flex-col items-center">
                <label className="block mb-3 font-semibold font-poppins">
                  Choisir un utilisateur :
                </label>
                <select
                      className="border rounded px-4 py-2 font-lobster"
                      value={selectedUser}
                      onChange={(e) => {
                        setSelectedUser(e.target.value);
                        setError("");
                      }}
                    >

                  <option value="">-- Sélectionnez --</option>
                  {users.map((u) => (
                    <option key={u.id} value={u.id.toString()}>
                      {u.username}
                    </option>
                  ))}
                </select>
              </div>

              {/* BUTTON */}
              <button
                className="md:mb-0 bg-[#b00101] font-lobster text-white px-6 py-2 rounded hover:bg-[#6f0c0c]"
                onClick={handleStartQuiz}
              >
                Démarrer le quiz
              </button>
                {error && (
                  <div className="mt-2 px-4 py-2 bg-red-600 text-white rounded font-poppins text-sm shadow-md animate-pulse">
                    {error}
                  </div>
                )}

            </div>

            {/* RIGHT IMG */}
            <img
              src={vinyl}
              alt="right"
              className="hidden md:block w-32 h-32 md:mb-0 md:w-48 md:h-48 animate-spin hover:scale-110 transition-transform"
            />

          </div>
        </div>

       <div className="h-14" />

             <img
              src={hommeGuitarre}
              alt="deco"
              className="w-40 md:w-64 mt-[-50] mb-10 md:mb-20"
            />

      </main>

      <Footer />
    </div>
  );
}
