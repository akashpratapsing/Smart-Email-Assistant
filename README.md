# 📧 Smart Email Assistant

Email Assistant is an **AI-powered productivity tool** that helps users handle emails more efficiently.
It uses **Spring Boot** as the backend, integrates **Google Generative AI (Gemini models)** for intelligence, and provides a **Chrome Extension** for seamless access inside the email workflow.

---

## 🚀 Features

* ✉️ **Email Reply Generation** – Automatically drafts professional, context-aware replies.
* 📄 **Email Summarizer** – Generates concise summaries of long emails.
* 🌐 **Chrome Extension Integration** – Easy-to-use interface directly inside Gmail (or any webmail).

---

## 🛠️ Tech Stack

* **Backend:** Spring Boot
* **AI Integration:** Google Generative AI (Gemini)
* **Frontend:** Chrome Extension

---

## 📂 Project Structure

```bash
email-assistant/
│
├── backend/                # Spring Boot backend
│   ├── src/main/java/...   # API & services
│   └── src/main/resources  # configs (application.properties)
│
├── extension/              # Chrome extension code
│   ├── manifest.json
│   ├── content.css
│   └── content.js
│
└── README.md
```

---

## ⚙️ Setup & Installation

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/your-username/email-assistant.git
cd email-assistant
```

### 2️⃣ Backend Setup (Spring Boot)

Navigate to the backend folder:

```bash
cd backend
```

Configure your Google Generative AI API key:

```properties
# application.properties
spring.application.name=email-assistant
gemini.api.key=${GEMINI_API_KEY}
```

Run the backend:

```bash
mvn spring-boot:run
```

API will be available at:

```
http://localhost:8080/api
```

---

### 3️⃣ Chrome Extension Setup

1. Open **Chrome** → go to `chrome://extensions/`.
2. Enable **Developer Mode**.
3. Click **Load unpacked** → select the `extension/` folder.
4. The extension will now appear in your browser toolbar.

---

## 📌 Usage

1. Open your email in Gmail (or supported webmail).
2. Use the Chrome Extension to:

   * Summarize emails.
   * Generate professional replies instantly.
3. The backend communicates with **Google GenAI (Gemini)** to generate results.

---

## 🔒 Security Notes

* Never expose your **API Key** in the frontend or repo.
* Store keys in environment variables (`GEMINI_API_KEY`).

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!
Feel free to fork the repo and open a PR.

---
