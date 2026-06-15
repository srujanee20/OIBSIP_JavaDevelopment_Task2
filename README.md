# Guess The Number Game

A simple and interactive console-based "Guess The Number" game built with **Java**. This project is part of the Oasis Infobyte Java Development Internship (Task 2). The game challenges users to guess a randomly generated number within a limited number of attempts across multiple rounds.

## 🚀 Features

- **Random Number Generation**: The game generates a random number between 1 and 100 for each round.
- **Limited Attempts**: Users have a maximum of 7 attempts to guess the correct number per round.
- **Interactive Feedback**: Provides helpful hints, indicating whether the guessed number is "Too HIGH" or "Too LOW".
- **Scoring System**: Points are awarded based on the number of attempts taken. Fewer attempts yield higher points. (10 points per remaining attempt).
- **Multiple Rounds**: Users can choose to play multiple rounds continuously.
- **Scoreboard**: A comprehensive scoreboard is displayed at the end of the game, showing total rounds played, rounds won, and the final total score.

## 🛠️ Technology Stack

- **Language**: Java
- **Standard Libraries**: `java.util.Scanner`, `java.util.Random`
- **Environment**: Console/Terminal

## 📂 Project Structure

- `guess-the-number/GuessTheNumber.java`: The core Java class containing the game logic, input handling, and scoring mechanisms.

## ⚙️ Setup and Installation

### Prerequisites
- **Java Development Kit (JDK)** installed on your system.

### Running the Application

1. **Navigate to the project directory**:
   ```bash
   cd guess-the-number
   ```

2. **Compile the Java file**:
   ```bash
   javac GuessTheNumber.java
   ```

3. **Run the compiled Java program**:
   ```bash
   java GuessTheNumber
   ```

## 🎮 How to Play

1. Run the application to start the game.
2. The system will think of a random number between **1 and 100**.
3. You have **7 attempts** to guess the number.
4. Enter your guess when prompted.
5. The system will tell you if your guess is **Too HIGH** or **Too LOW**.
6. If you guess the number correctly within the given attempts, you win the round and score points!
7. After the round ends, you can type `yes` to play another round or `no` to exit and view your final scoreboard.
