# 🌐 DOCKER-SpringBoot-MySql + React-TypeScript-Tailwind  Project

# Quiz Demo Application 


---

This project is a **full-stack quiz application** with a **React frontend** and **Spring Boot backend**, using **H2 in-memory database**.

- **Frontend:** React + TypeScript, Vite, Tailwind CSS, React Router
- **Backend:** Java Spring Boot REST API, H2 database
- **Dockerized:** Both frontend and backend can run fully in Docker

---

## Table of Contents

1. [Services](#services)
2. [Docker's Global Structure](#-dockers-global-structure)
3. [Prerequisite](#prerequisite)
4. [Quick-Start](#-quick-start)
    - [Option 1 – With Docker (Best choice) ](#option-1--with-docker-best-choice-)
    - [Option 2 – Run Locally (Development)](#option-2--run-locally-development-)
5. [Environment Variables](#-environment-variables)
6. [Application Access](#-application-access-)
7. [H2 Console Settings](#h2-console-settings)
8. [Stop and Clean](#-stop-and-clean)
    - [Stop the Services](#stop-the-services)
    - [Remove Containers and Volumes](#remove-containers-and-volumes)
    - [Complete Docker's Clean](#complete-dockers-clean)
    - [Restart](#restart)
9. [Disclaimer](#-disclaimer)

---

## Services

The project consists of the following services:

| Service      | Description                                  | Port                  |
|-------------|----------------------------------------------|---------------------|
| `quizB`     | Spring Boot backend (Quiz API + H2 DB)      | `8086`              |
| `quiz-front`| React frontend served with Nginx            | `5173`              |

**Note:** H2 database is in-memory, no external DB required.

---


## 🏛️ Docker's Global Structure
```
📦 Quiz-demo-master
│
├── 🎨 quiz-front│
│   ├── 🧩 components
│   └── 🐳📄 Dockerfile
│   
├── 🧠 quizB
│   ├── 🌱 Spring Boot
│   └── 🐳📄 Dockerfile
│
└── 🐋 docker-compose.yml

```
---

## Prerequisite

- **JDK 17 or over** (for local dev)
- **Maven 3.9 or over** (for local dev)
- **Docker** 
- **Docker Compose** - (that comes with Docker Desktop)
- **Java IDE** - IntelliJ IDEA, Eclipse... (for local dev)
- **React IDE** - VsCode... (for local dev)

---

## ⚡ Quick Start

### Option 1 : With Docker (Best choice) 🐳

### Linux / macOS

```bash
 1. Clone the project from Git if necessary
git clone https://github.com/guigol/Quiz-demo-master.git

2. In the root directory (Quiz-demo-master), build and start all the services.
./build.sh
./start.sh

The front end Shipping Service can be reached at :
http://localhost:5173
```

### Windows

```bash
1. Clone the project from Git if necessary
# git clone <repository-url>

2. In the root directory (Quiz-demo-master), build and start all the services.
./build.bat
./start.bat

The Frontend Quiz can be reached at :
# http://localhost:5173
```

### Option 2 : Run Locally (Development) 


1. For FrontEnd, see "Getting Started" at [Readme.md](./quiz-front/Readme.md)

2. For BackEnd, see "Getting Started" at [Readme.md](./quizB/Readme.md)

---

## 📋 Environment Variables

Frontend connects to the backend using the environment variable VITE_API_URL.

In quiz-front/.env (for Docker) :

`VITE_API_URL=http://quizB:8086`


**Note** : The backend service name quizB matches the Docker Compose service, allowing internal network communication.

---
## 💻 Application Access :

- Frontend: http://localhost:5173
- Backend API: http://localhost:8086
- H2 Console: http://localhost:8086/h2-console

---
## H2 Console Settings

1. Clic on http://localhost:8086/h2-console
2. Connection settings :
   - **JDBC URL :** `jdbc:h2:mem:quizdb?createDatabaseIfNotExist=true`
   - **User Name :** `sa`
   - **Password :** `sa`


---


## 🔄 Stop and Clean

### Stop the Services

```bash
# Linux/macOS
./stop.sh

# Windows
./stop.bat

# Docker
docker-compose down
```

---

### Remove Containers and Volumes

```bash
# Stop and remove the Containers and Volumes
docker-compose down -v

# Remove images
docker-compose down -v --rmi all
```

---

### Complete Docker's Clean

> ⚠️ **Beware :** All Docker's containers, images and volumes will be deleted (not only this project)

```bash
# Stop all containers
docker stop $(docker ps -aq)

# Remove all containers
docker rm $(docker ps -aq)

# Remove all images
docker rmi $(docker images -q)

# Cleaning the system (recommended)
docker system prune -a --volumes
```

---

### Restart

```bash
# Stop and clean
docker-compose down -v

# Rebuild and restart
docker-compose up --build -d

# Check the state
docker-compose ps
```

---

## 📝 Disclaimer


```
Copyright (c) 2029

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, 
EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES
OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, 
DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE,
ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR 
OTHER DEALINGS IN THE SOFTWARE.
```






