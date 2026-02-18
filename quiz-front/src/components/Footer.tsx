import octopus from "../assets/octopus.svg";

export default function Footer() {
  return (
    <footer className="bg-[#434140] text-white p-4 text-center flex items-center justify-center gap-2">
      <span>&copy; 2026 Quiz R'n'R.</span>

      <img
        src={octopus}
        alt="Octopus"
        className="w-6 h-6 inline-block"
      />

      <span>Tous droits réservés.</span>
    </footer>
  );
}
