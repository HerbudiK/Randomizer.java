# 🎲 Randomizer Game (Java)

**Randomizer** is a simple console game written in Java where the player has to guess a randomly generated number.
The game provides hints to help the player find the correct number.

## 📌 About the Project

This project was created to practice:

* Java basics
* Methods
* Conditions and loops
* User input with `Scanner`
* Simple game logic

The program generates a random number depending on the selected difficulty level, and the player must guess it.

## 🎮 How the Game Works

1. The player chooses a difficulty level:

    * Easy → number between **0 and 10**
    * Medium → number between **0 and 50**
    * Hard → number between **0 and 100**

2. The game generates a random number.

3. The player tries to guess the number.

4. The program gives hints:

    * The number is **higher**
    * The number is **lower**

5. The game ends when the player guesses the correct number.

## 🧠 Example Gameplay

```
Inserisci quale livello vuoi fare:
1.Easy (0 - 10)
2.Medium (0 - 50)
3.Hard (0 - 100)

1
Inserisci numero da 0 a 10
5
Numero generato è piu' grande del numero: 5
7
Numero generato è piu' piccolo del numero: 7
6
Hai vinto!
Numero generato e' 6
```

## 🛠 Technologies Used

* Java
* Console input/output
* Random number generation (`Math.random()`)

## ▶️ How to Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/your-username/randomizer-game.git
```

### 2. Open the project

Open it in:

* IntelliJ IDEA
* Eclipse
* VS Code
* or any Java IDE

### 3. Compile the program

```bash
javac Randomizer.java
```

### 4. Run the program

```bash
java Randomizer
```

## 📂 Project Structure

```
Randomizer
 └── Randomizer.java
```

## 🚀 Possible Improvements

* Add a **score system**
* Count the number of attempts
* Add a **play again** option
* Improve the UI messages
* Create a **GUI version (Swing or JavaFX)**

## 👨‍💻 Author
HerbudiK
