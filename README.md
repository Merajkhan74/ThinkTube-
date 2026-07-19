# 🎥 ThinkTube - AI Powered Video Learning Platform

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen?style=for-the-badge&logo=springboot)
![React](https://img.shields.io/badge/React-19-blue?style=for-the-badge&logo=react)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue?style=for-the-badge&logo=mysql)
![Tailwind CSS](https://img.shields.io/badge/Tailwind_CSS-3.x-38BDF8?style=for-the-badge&logo=tailwind-css)
![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

---

# 📖 Overview

ThinkTube is an **AI-powered video learning platform** that enables users to upload educational videos, create channels, and stream videos using **HLS (HTTP Live Streaming)** technology.

The platform provides a modern learning experience with features like **AI-powered quiz generation**, **video transcript support**, **secure authentication**, **video management**, and **responsive UI**.

---

# ✨ Features

### 🔐 Authentication
- User Registration
- User Login
- Secure Authentication
- Role Based Authorization

### 👤 User Management
- User Profile
- Channel Creation
- Channel Management

### 🎥 Video Management
- Upload Videos
- Upload Thumbnails
- Edit Video Details
- Delete Videos
- Video Categories
- Video Tags
- Transcript Support
- Privacy Controls
- Language Selection

### 📺 Streaming
- HLS Video Streaming
- Adaptive Streaming
- Fast Video Loading

### 🤖 AI Features
- AI Quiz Generation
- Transcript Processing

### 📊 Additional Features
- Pagination
- Video View Counter
- Responsive UI

---

# 🛠 Tech Stack

| Category | Technology |
|----------|------------|
| Frontend | React.js |
| Styling | Tailwind CSS |
| Routing | React Router |
| Backend | Spring Boot |
| ORM | Hibernate |
| Database | MySQL |
| Build Tool | Maven |
| Video Processing | FFmpeg |
| Streaming | HLS (HTTP Live Streaming) |
| API Testing | Postman |
| Version Control | Git & GitHub |

---

# 🏗 Project Architecture

```text
                React Frontend
                      │
          REST API (HTTP Requests)
                      │
              Spring Boot Backend
                      │
        ┌─────────────┴─────────────┐
        │                           │
     MySQL Database          FFmpeg + HLS
        │                           │
        └─────────────┬─────────────┘
                      │
              Video Storage
```

---

# 📂 Project Structure

```text
ThinkTube
│
├── thinktube_frontend
│   ├── src
│   ├── components
│   ├── pages
│   ├── services
│   ├── assets
│   └── App.jsx
│
├── thinktube_backend
│   ├── controller
│   ├── service
│   ├── repository
│   ├── entity
│   ├── security
│   ├── config
│   └── ThinkTubeApplication.java
│
└── uploads
    ├── videos
    └── thumbnails
```

---

# ⚙ Installation

## Clone Repository

```bash
git clone https://github.com/your-username/ThinkTube.git
```

---

## Backend Setup

```bash
cd thinktube_backend
```

Configure **application.properties**

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/thinktube
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Run Spring Boot Application

---

## Frontend Setup

```bash
cd thinktube_frontend

npm install

npm run dev
```

---

# 📁 Upload Folder

Create folders

```text
D:\thinktube_videos
│
├── videos
└── thumbnails
```

Backend Configuration

```java
private final String VIDEO_DIR = "D:/thinktube_videos/videos/";
private final String THUMB_DIR = "D:/thinktube_videos/thumbnails/";
```

---

# 🌐 API Endpoints

## Authentication

| Method | Endpoint |
|----------|----------------|
| POST | /api/auth/register |
| POST | /api/auth/login |

---

## Channel

| Method | Endpoint |
|----------|----------------|
| POST | /api/channels |
| GET | /api/channels/{id} |

---

## Videos

| Method | Endpoint |
|----------|---------------------------|
| POST | /api/videos/upload |
| GET | /api/videos |
| GET | /api/videos/{id} |
| GET | /api/videos/user/{userId} |
| GET | /api/videos/page?page=0&size=10 |
| PUT | /api/videos/{id} |
| PUT | /api/videos/view/{id} |
| DELETE | /api/videos/delete/{id} |

---

# 📸 Screenshots

## 🏠 Home Page

_Add Screenshot_

---

## 📤 Upload Video

_Add Screenshot_

---

## ▶ Video Player

_Add Screenshot_

---

## 👤 Dashboard

_Add Screenshot_

---

# 🚀 Future Enhancements

- 🤖 AI Video Recommendation
- 💬 Comments System
- 👍 Like & Dislike
- 🔔 Notifications
- 📂 Playlist Support
- ❤️ Watch Later
- 📜 Watch History
- 📡 Live Streaming
- ☁ AWS S3 Storage
- 📊 Analytics Dashboard
- 📧 Email Verification

---

# 👨‍💻 Developer

**Meraj Khan**

Java Full Stack Developer

GitHub:
https://github.com/Merajkhan747

LinkedIn:
(Add Your LinkedIn Profile)

---

# ⭐ Support

If you like this project, don't forget to **Star ⭐ this repository**.

---

# 📜 License

This project is developed for **educational purposes**.

Feel free to use, modify, and contribute.

---

# ❤️ Thank You

Thank you for visiting **ThinkTube**.

Happy Coding 🚀
