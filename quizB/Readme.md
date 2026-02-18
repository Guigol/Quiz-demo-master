# 🎸 Quiz Rock'n'Roll BackEnd


![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen?style=flat-square&logo=spring)
![Maven](https://img.shields.io/badge/Maven-3.9+-red?style=flat-square&logo=apache-maven)
![Docker](https://img.shields.io/badge/Docker-Enabled-2496ED?style=flat-square&logo=docker)


---

## 📚 Table of Contents

- [⚙️ Backend stack](#️-backend-stack)
- [📝 Concept](#-concept)
- [🏭 Structure](#-structure)
- [☕ Prerequisites](#-prerequisites)
- [🚀 Getting Started (No Docker)](#-getting-started-no-docker)
    - [Clone the repository](#clone-the-repository)
    - [Configure the application](#configure-the-application)
    - [Run the application locally](#run-the-application-locally)
- [🔌 API Endpoints (Backend)](#-api-endpoints-backend)
- [🧠 Normalized Scoring](#-normalized-scoring)
    - [Total score calculation](#total-score-calculation)



---
## ⚙️ Backend stack
- Java (Spring Boot)
- Maven
- REST API
- Quiz session management
- Score calculation
- H2 memory Database
---

## 📝 Concept

---

| Concept         | ID                   |
|-----------------|----------------------|
| Play            | `sessionId`          |
| Submit          | `sessionId + quizId` |
| History         | `quizId + userId`    |
| **LeaderBoard** | **`quizId`** ✅       |

---

## 🏭 Structure

```
📂 src
└── 📂 main
    └── 📂 java
        └── 📂 quizB
            └── 📂 demo
                └── 📂 quiz
                    ├── 📂 config
                    │   └── 📄 QuizDataLoader.java
                    │
                    ├── 📂 controllers
                    │   ├── 📄 QuizController.java
                    │   └── 📄 UserController.java
                    │
                    ├── 📂 dtos
                    │   ├── 📄 AnswerDTO.java
                    │   ├── 📄 GlobalLeaderboardDTO.java
                    │   ├── 📄 QuestionDTO.java
                    │   ├── 📄 QuizDTO.java
                    │   ├── 📄 QuizLeaderboardDTO.java
                    │   ├── 📄 QuizResultDTO.java
                    │   ├── 📄 QuizResultHistoryDTO.java
                    │   └── 📄 SubmitQuizRequest.java
                    │
                    ├── 📂 entities
                    │   ├── 📄 Answer.java
                    │   ├── 📄 Question.java
                    │   ├── 📄 QuestionImage.java
                    │   ├── 📄 QuestionType.java
                    │   ├── 📄 Quiz.java
                    │   ├── 📄 QuizResult.java
                    │   ├── 📄 QuizSession.java
                    │   └── 📄 User.java
                    │
                    ├── 📂 mapper
                    │   └── 📄 QuizMapper.java
                    │
                    ├── 📂 repositories
                    │   ├── 📄 AnswerRepository.java
                    │   ├── 📄 QuestionImageRepository.java
                    │   ├── 📄 QuestionRepository.java
                    │   ├── 📄 QuizRepository.java
                    │   ├── 📄 QuizResultRepository.java
                    │   ├── 📄 QuizSessionRepository.java
                    │   └── 📄 UserRepository.java
                    │
                    ├── 📂 services
                    │   ├── 📄 QuizService.java
                    │   └── 📄 SessionService.java
                    │
                    └── 📄 QuizApplication.java

    

```
---
## ☕ Prerequisites

Make sure the following tools are installed on your system:

- Java 17 or higher
- Maven 3.8+
- Intellij or Eclipse (or any IDE)
- Git

---
## 🚀 Getting Started (No Docker)

### Clone the repository

```bash
git clone https://github.com/guigol/Quiz-demo-master.git
cd Quiz-demo-master/quizB
```
### Configure the application

Update the application configuration if needed:

- src/main/resources/application.yml (or application.properties)
- Database connection settings
- Server port
- Environment-specific variables

---
### Run the application locally

Build and run the JAR manually :

```bash
mvn clean package
java -jar target/quizB-*.jar
```
Or start Spring Boot application using Maven :

```bash
mvn spring-boot:run

```

---

## 🔌 API Endpoints (Backend)

| Method | Endpoint                  | Description                  |
|------|---------------------------|------------------------------|
| GET  | `/api/quizzes/{id}`        | Get quiz details             |
| POST | `/api/quizzes/{id}/start`  | Start a quiz session         |
| POST | `/api/quizzes/{id}/submit` | Submit answers and get score |
| GET  | `/api/quizzes/leaderboard/global`         | Global leaderboard           |


Backend runs by default on: http://localhost:8086/api/quizzes

---

## 🧠 Normalized Scoring

Each quiz question may have **multiple correct answers**.
This model allows **partial scoring** for multi-answer questions.
The scoring follows a simple **box-by-box rule**:

- **+1 point** for each correct answer selected
- **0 points** for:
    - correct answers not selected
    - incorrect answers selected
- **No negative points** (wrong selections are not penalized)

Before scoring, the system validates that all submitted answer IDs belong to the corresponding question.  
If an invalid answer is detected, the quiz submission is rejected.

The score for a question is therefore equal to the **number of correct answers selected**.
This ensures data integrity and prevents cross-question or forged submissions.


### Total score calculation

- Each question score is added to the global score.
- The **final score** is the sum of all question scores.
- The **maximum possible score** is predefined using a fixed points-per-question mapping.

The result returned to the user includes:
- the total score
- the maximum possible score
- a detailed score breakdown per question
