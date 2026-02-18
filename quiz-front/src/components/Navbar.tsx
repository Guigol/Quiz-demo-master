import { NavLink } from "react-router-dom";
import logo from "../assets/guitarElec.png";

export default function Navbar() {
  return (
    <nav className="bg-[#111] font-lobster text-white px-6 py-4 flex justify-between items-center">
      {/* TITLE + LOGO */}
      <div className="flex items-center gap-3">
        <span className="font-bold text-xl">
          Quiz Rock'n'Roll !!
        </span>

        <img
          src={logo}
          alt="Logo Quiz Rock'n'Roll"
          className="w-14 h-14"
        />
      </div>

      {/* MENU */}
      <div className="space-x-6">
        <NavLink
          to="/"
          className={({ isActive }) =>
            isActive
              ? "text-[#b00101]"
              : "hover:text-[#b00101]"
          }
        >
          Accueil
        </NavLink>

        <NavLink
          to="/leaderboard"
          className={({ isActive }) =>
            isActive
              ? "text-[#b00101]"
              : "hover:text-[#b00101]"
          }
        >
          Classement
        </NavLink>
      </div>
    </nav>
  );
}
