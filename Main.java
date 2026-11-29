package quiz;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create Quiz object
        Quiz quiz = new Quiz(scanner);

        // Question 1
        quiz.addQuestion(new Question(
                "Which keyword is used to create a class in Java?",
                new String[]{
                        "A. method",
                        "B. class",
                        "C. object",
                        "D. create"
                },
                'B'
        ));

        // Question 2
        quiz.addQuestion(new Question(
                "Which method is the entry point of a Java program?",
                new String[]{
                        "A. start()",
                        "B. run()",
                        "C. main()",
                        "D. execute()"
                },
                'C'
        ));

        // Question 3
        quiz.addQuestion(new Question(
                "Which data type is used to store whole numbers?",
                new String[]{
                        "A. float",
                        "B. double",
                        "C. char",
                        "D. int"
                },
                'D'
        ));

        // Question 4
        quiz.addQuestion(new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[]{
                        "A. implements",
                        "B. extends",
                        "C. inherits",
                        "D. super"
                },
                'B'
        ));

        // Question 5
        quiz.addQuestion(new Question(
                "Which symbol is used to end a statement in Java?",
                new String[]{
                        "A. :",
                        "B. ,",
                        "C. ;",
                        "D. ."
                },
                'C'
        ));

        // Welcome message
        System.out.println("====================================");
        System.out.println("         WELCOME TO JAVA QUIZ");
        System.out.println("====================================");

        // Get candidate name
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        // Start quiz
        quiz.startQuiz(name);

        // Close Scanner
        scanner.close();

    }
}

		    	   
	
	
