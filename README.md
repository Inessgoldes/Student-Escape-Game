# 🎓 Student Escape - 3 Lane Game

A simple endless runner game developed in Kotlin for Android.

## 📱 About the Game

**Student Escape** is a three-lane obstacle avoidance game where a student tries to escape falling exams.

The player can move left and right between three lanes while avoiding obstacles. Each collision costs one life, and after losing all three lives, the game automatically restarts.

## 🎮 Gameplay

<img src="Screenshots/gameplay.png" width="300" alt="Student Escape Gameplay">
## ✨ Features

- Three-lane obstacle avoidance game
- Left and right movement controls
- Randomly generated falling exams
- Three lives displayed as hearts
- Toast notifications and vibration on collision
- Game Over notification after losing all lives
- Automatic restart with three lives
- Endless gameplay

## 📂 Project Structure

The application is organized into three main classes:

- **MainActivity.kt** — Handles the user interface, button clicks, and game timer.
- **GameManager.kt** — Manages player movement, obstacles, collisions, and lives.
- **SignalManager.kt** — Handles Toast notifications and vibration.


#