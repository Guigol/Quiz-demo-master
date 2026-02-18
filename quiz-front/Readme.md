# 🎸 Quiz Rock'n'Roll FrontEnd

##  React + TypeScript + Vite + Tailwind

A full-stack Rock'n'Roll themed quiz application where users can answer timed questions, see their scores, and compete on a global leaderboard.

The project focuses on a clean UI, smooth user experience, and a clear separation between frontend and backend logic.

---

### 👉 Features

- User selection before starting a quiz
- Timed quizzes with single-choice and multiple-choice questions
- Image-based questions
- Real-time countdown timer
- Quiz result summary with per-question score
- Global leaderboard
- Tailwind-powered responsive layout (mobile / desktop)
- Subtle animations (fade, slide, float)

---

## 🛠️ Tech Stack

### Frontend
- React + TypeScript
- Tailwind CSS
- React Router
- REST API consumption
- Vite bundle

---

## 📁 Frontend Project Structure

```

📂 quiz-front
├── 📂 src
│   ├── 📂 assets
│   │   ├── 📄 goldMusicalNote.png
│   │   ├── 📄 vinylrecord.png
│   │   └── 📄 hommeGuitarre.gif
│   │   └── 📄 ...
│   │
│   │
│   ├── 📂 components
│   │   ├── 📄 Navbar.tsx
│   │   └── 📄 Footer.tsx
│   │
│   ├── 📂 pages
│   │   ├── 📄 HomePage.tsx
│   │   ├── 📄 QuizPage.tsx
│   │   └── 📄 GlobalLeaderboardPage.tsx
│   │
│   ├── 📂 services
│   │   ├── 📄 quizApi.ts
│   │   └── 📄 quizService.ts
│   │
│   ├── 📂 types
│   │   └── 📄 quiz.ts
│   │
│   ├── 📄 App.tsx
│   ├── 📄 main.tsx
│   └── 📄 index.css
│
├── 📂 public
│    └── 📄 silhouetGuitar.png
│
└── 📄 vite.config.ts

```
    
---

## 🎨 UI, Images & Animations

- Gold musical notes with subtle animations
- Fade-in and slide-in effects for images
- Hover effects on buttons and icons
- Tailwind custom animations via `@keyframes`
- The questions images are coming from the [Backend](../quizB/src/main/resources/static/images) (see [Readme.md](../quizB/Readme.md) in quizB)
- The other images are located in [quiz-front/src/assets](./src/assets)


---

## ▶️ Getting Started


### 1. Clone the repository

```bash
git clone https://github.com/guigol/Quiz-demo-master.git
cd quiz-front

```
### 2. Install
```bash
npm install
npm run dev


```
### 3. Frontend runs on:

http://localhost:5173