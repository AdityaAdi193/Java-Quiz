package quiz;

import java.util.ArrayList;
import java.util.Scanner;

public class Quiz {

    private ArrayList<Question> questions;
    private Scanner scanner;

    public Quiz(Scanner scanner) {
        this.scanner = scanner;
        questions = new ArrayList<>();
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public void startQuiz(String name) {

        int score = 0;

        System.out.println("\n========== JAVA QUIZ ==========");
        System.out.println("Candidate: " + name);

        for (int i = 0; i < questions.size(); i++) {

            Question q = questions.get(i);

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(q.getQuestion());

            String[] options = q.getOptions();

            for (String option : options) {
                System.out.println(option);
            }

            String answer;

            while (true) {
                System.out.print("Enter your answer (A/B/C/D): ");
                answer = scanner.nextLine().trim();

                if (answer.matches("(?i)[ABCD]")) {
                    break;
                }

                System.out.println("Invalid input! Please enter A, B, C or D.");
            }

            String correctAnswer =
                    String.valueOf(q.getCorrectAnswer()).trim();

            if (answer.equalsIgnoreCase(correctAnswer)) {
                System.out.println("Correct answer!");
                score++;
            } else {
                System.out.println("Wrong answer!");
                System.out.println("Correct answer: " + correctAnswer);
            }
        }

        double percentage = (score * 100.0) / questions.size();

        System.out.println("\n========== QUIZ RESULT ==========");
        System.out.println("Candidate: " + name);
        System.out.println("Total Questions: " + questions.size());
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (questions.size() - score));
        System.out.printf("Percentage: %.2f%%\n", percentage);

        if (percentage >= 80) {
            System.out.println("Excellent performance!");
        } else if (percentage >= 50) {
            System.out.println("Good job! Keep practicing.");
        } else {
            System.out.println("Keep learning and try again!");
        }
    }
}

