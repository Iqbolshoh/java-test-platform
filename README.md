# 📚 Java Test Platform

![Java](https://img.shields.io/badge/Java-8+-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-007396?style=flat-square)
![Single file](https://img.shields.io/badge/source-1_file-blueviolet?style=flat-square)
![No dependencies](https://img.shields.io/badge/dependencies-none-lightgrey?style=flat-square)
![License](https://img.shields.io/badge/license-MIT-green?style=flat-square)

**Java Test Platform** is a small desktop vocabulary quiz written in plain **Java Swing**. It shows an English word, offers three Uzbek translations, gives you **15 seconds** to pick one and adds **10 points** for every correct answer. After the last word a dialog sums up your correct, incorrect and skipped answers and your total score.

![Quiz window](./screenshots/answer-selected.jpg)

## 📑 Table of Contents

- [Features](#-features)
- [Screenshots](#-screenshots)
- [How to Use](#-how-to-use)
- [Getting Started](#-getting-started)
- [Project Structure](#-project-structure)
- [Tech Stack](#-tech-stack)
- [Contributing](#-contributing)
- [License](#-license)
- [Connect with Me](#-connect-with-me)

## ✨ Features

- ⏳ **15-second timer** on every question; when it reaches zero the quiz moves on by itself.
- 🎭 **Shuffled choices**: the correct translation plus two *different* wrong ones, in random order each time.
- 🏆 **Scoring**: 10 points per correct answer, shown live as `Question: 7/10 | Score: 40`.
- ⏭️ **Skips are counted**: a question left unanswered (or answered by pressing *Next* with nothing selected) is reported as skipped.
- ✅ **Final summary**: correct, incorrect and skipped answers and the total score in one dialog.
- 🇺🇿 **English → Uzbek vocabulary**: 10 sports and everyday words, with Uzbek in the new Latin alphabet (`burğulaş`, `dubulğa`, `qölqop` …).
- 📦 **One file, no dependencies**: just a JDK.

## 📸 Screenshots

The screenshots come from a real run of `src/Test.java`. The server that took them has no display, so the Swing window was drawn off-screen (headless) and placed in a window frame.

| New question | Answer selected |
| :---: | :---: |
| ![New question](./screenshots/question.jpg) | ![Answer selected](./screenshots/answer-selected.jpg) |
| **Mid-quiz score** | **Final result** |
| ![Mid-quiz score](./screenshots/mid-quiz.jpg) | ![Final result](./screenshots/result.jpg) |

> 💡 Each word also has an emoji hint (🛠️ ⛑️ ⛸️ …) under it. Swing can't draw colour emoji, so how it looks depends on your system fonts: Windows shows a monochrome symbol, and a machine with no emoji font (like the one that took these screenshots) shows nothing.

## 🧭 How to Use

1. ▶️ Start the app. The first word appears and the timer starts at 15 seconds.
2. 🔘 Pick the Uzbek translation you think is right.
3. ➡️ Press **Next Question ->**, or let the timer run out.
4. 🔁 Repeat for all 10 words.
5. 🏁 Read your summary and press **OK** to close the app.

## 🚀 Getting Started

### Requirements

- ☕ **JDK 8 or newer** (tested with OpenJDK 21)
- 🖥️ A desktop session (Swing needs a display)

### Compile and run

```bash
git clone https://github.com/Iqbolshoh/java-test-platform.git
cd java-test-platform

javac -encoding UTF-8 -d out src/Test.java
java -cp out Test
```

On JDK 11+ you can also skip the compile step:

```bash
java -Dfile.encoding=UTF-8 src/Test.java
```

You can also open the folder in **IntelliJ IDEA** (the `.iml` file is included), **Eclipse** or **NetBeans** and run `Test.main`.

### Add your own words

Edit the `questions` array at the top of `Test.java`. Each row is `{English word, Uzbek translation, emoji}`:

```java
{"Glove", "qölqop", "🧤"},
```

Translations should be unique, because answers are checked by comparing text.

## 🗂 Project Structure

```
java-test-platform/
├── src/
│   └── Test.java            # Swing UI, quiz logic, timer and vocabulary data
├── screenshots/             # README screenshots
├── java-test-platform.iml   # IntelliJ IDEA module
├── .idea/                   # IntelliJ IDEA project settings
├── .gitignore
├── LICENSE
└── README.md
```

## 🛠 Tech Stack

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-007396?style=for-the-badge&logo=java&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white)

- 🪟 `JFrame`, `JLabel`, `JRadioButton` + `ButtonGroup`, `JButton` for the UI
- ⏱️ `javax.swing.Timer` for the per-question countdown
- 🔀 `Collections.shuffle` for choosing and ordering the answers
- 💬 `JOptionPane` for the final summary

## 🤝 Contributing

Contributions are welcome! Some ideas:

- 📄 load words from a CSV/JSON file instead of the hard-coded array;
- 🔄 shuffle the order of the questions too;
- 🎚️ pick the number of questions and the time limit at start-up;
- 🧾 show the correct answer after a wrong pick;
- 🖼️ draw the emoji hints as images so they look the same on every system.

1. Fork the repository.
2. Create a branch: `git checkout -b feature/my-idea`.
3. Commit your changes: `git commit -m "Add my idea"`.
4. Push the branch and open a pull request.

## 📄 License

This project is open-source and available under the [MIT License](./LICENSE).

## 📬 Connect with Me

💬 I love meeting new people and discussing tech, business, and creative ideas. Let's connect! You can reach me on these platforms:

<div align="center">

[![Website](https://img.shields.io/badge/Website-4285F4?style=for-the-badge&logo=googlechrome&logoColor=white)](https://iqbolshoh.uz)
[![Gmail](https://img.shields.io/badge/Gmail-EA4335?style=for-the-badge&logo=gmail&logoColor=white)](mailto:iilhomjonov777@gmail.com)
[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/iqbolshoh)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://linkedin.com/in/iqbolshoh)
[![Telegram](https://img.shields.io/badge/Telegram-26A5E4?style=for-the-badge&logo=telegram&logoColor=white)](https://t.me/+998997799333)
[![WhatsApp](https://img.shields.io/badge/WhatsApp-25D366?style=for-the-badge&logo=whatsapp&logoColor=white)](https://wa.me/998997799333)
[![Instagram](https://img.shields.io/badge/Instagram-E4405F?style=for-the-badge&logo=instagram&logoColor=white)](https://instagram.com/iqbolshoh.dev)
[![X](https://img.shields.io/badge/X-000000?style=for-the-badge&logo=x&logoColor=white)](https://x.com/iqbolshoh_dev)
[![YouTube](https://img.shields.io/badge/YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://www.youtube.com/@iqbolshoh_dev)

</div>
