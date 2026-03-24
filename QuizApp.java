import java.util.Scanner;

class QuizApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "1. What is the capital of India?",
            "2. Which language is used for Android development?",
            "3. What is 2 + 2?",
            "4. Which data structure uses FIFO?"
        };

        String[][] options = {
            {"A. Chennai", "B. Delhi", "C. Mumbai", "D. Kolkata"},
            {"A. Python", "B. Java", "C. C++", "D. Swift"},
            {"A. 3", "B. 4", "C. 5", "D. 6"},
            {"A. Stack", "B. Queue", "C. Tree", "D. Graph"}
        };

        char[] answers = {'B', 'B', 'B', 'B'};

        int score = 0;

        for (int i = 0; i < questions.length; i++) {

            System.out.println(questions[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println(options[i][j]);
            }

            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = sc.next().toUpperCase().charAt(0);

            if (userAnswer == answers[i]) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + answers[i] + "\n");
            }
        }

        System.out.println("Your score: " + score + "/" + questions.length);

        if (score == questions.length) {
            System.out.println("Excellent!");
        } else if (score >= 2) {
            System.out.println("Good job!");
        } else {
            System.out.println("Keep practicing!");
        }

        sc.close();
    }
}