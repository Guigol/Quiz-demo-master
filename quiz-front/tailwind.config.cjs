/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {
      fontFamily: {
        lobster: ["Lobster", "open-sans"],  
        poppins: ["Poppins", "sans-serif"],
      },
    },
  },
  plugins: [],
};
