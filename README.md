# Java Quiz Application

A simple console-based Quiz Application developed using Core Java. This project allows users to answer multiple-choice questions (MCQs), calculates their scores, and displays their final performance.

## Project Overview

The Java Quiz Application is a beginner-friendly Core Java project designed to demonstrate fundamental Java programming concepts such as classes, objects, constructors, ArrayList, loops, conditional statements, and user input handling.

## Features

- Candidate name input
- Multiple-choice questions (MCQs)
- Four options for each question (A, B, C, D)
- Input validation
- Automatic answer verification
- Real-time correct and incorrect answer feedback
- Final score calculation
- Percentage calculation
- Performance-based result message

## Technologies Used

- Java
- Core Java
- Eclipse IDE
- JDK 17
- Java Collections Framework (ArrayList)

## Project Structure

```text
JavaQuizApplication/
│
├── src/
│   └── quiz/
│       ├── Main.java
│       ├── Question.java
│       └── Quiz.java
│
└── README.md
```

## Class Description

### 1. Main.java
- Entry point of the application.
- Creates the Quiz object.
- Adds questions and their correct answers.
- Accepts the candidate's name.
- Starts the quiz.

### 2. Question.java
- Stores the question.
- Stores the four answer options.
- Stores the correct answer.
- Provides getter methods to retrieve question details.

### 3. Quiz.java
- Maintains the list of questions using ArrayList.
- Displays questions and options.
- Accepts and validates user answers.
- Checks answers and calculates the score.
- Displays the final quiz result.

## How to Run the Project

1. Install JDK 17 or later.
2. Install Eclipse IDE for Java Developers.
3. Clone this repository:

```bash
git clone https://github.com/YOUR-USERNAME/JavaQuizApplication.git
```

4. Open Eclipse IDE.
5. Import the project into Eclipse.
6. Open `Main.java`.
7. Right-click and select **Run As → Java Application**.
8. Enter your name and start answering the questions.

## Sample Output

```text
====================================
         WELCOME TO JAVA QUIZ
====================================

Enter your name: Aditya

========== JAVA QUIZ ==========
Candidate: Aditya

Question 1
Which keyword is used to create a class in Java?
A. method
B. class
C. object
D. create

Enter your answer (A/B/C/D): B
Correct answer!

========== QUIZ RESULT ==========
Candidate: Aditya
Total Questions: 5
Correct Answers: 5
Wrong Answers: 0
Percentage: 100.00%
Excellent performance!
```

## Core Java Concepts Practiced

- Classes and Objects
- Constructors
- Encapsulation
- ArrayList
- Scanner Class
- For Loop
- While Loop
- If-Else Statements
- String Comparison
- Methods
- Basic Input Validation

## Future Enhancements

- Add more quiz questions.
- Introduce easy, medium, and hard difficulty levels.
- Add a countdown timer.
- Add different question categories.
- Store quiz scores in a file or database.
- Create a graphical user interface (GUI).
- Add a leaderboard.

## Learning Objective

The main objective of this project is to improve Core Java programming skills through a practical application and understand how Java concepts work together in a real-world mini project.

## Author

Aditya R S

**Project:** Java Quiz Application  
**Language:** Java  
**Category:** Core Java Mini Project
