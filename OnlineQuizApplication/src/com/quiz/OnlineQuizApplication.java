package com.quiz;

import java.util.ArrayList;
import java.util.Scanner;

public class OnlineQuizApplication {

    public static void main(String[] args) {

        ArrayList<Question> questions = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        questions.add(new Question(
                "Which language is used for Java development?",
                new String[]{"Python", "Java", "C++", "PHP"}, 2));

        questions.add(new Question(
                "Which keyword is used to create an object?",
                new String[]{"class", "static", "new", "void"}, 3));

        questions.add(new Question(
                "Which collection allows duplicate elements?",
                new String[]{"Set", "Map", "List", "None"}, 3));

        questions.add(new Question(
                "Which method is the starting point of Java?",
                new String[]{"start()", "main()", "run()", "execute()"}, 2));

        questions.add(new Question(
                "Which company developed Java?",
                new String[]{"Microsoft", "Google", "Sun Microsystems", "Apple"}, 3));

        int score = 0;

        System.out.println("===== Online Quiz Application =====");

        for (int i = 0; i < questions.size(); i++) {

            Question q = questions.get(i);

            System.out.println("\nQuestion " + (i + 1) + ": " + q.question);

            for (int j = 0; j < q.options.length; j++) {
                System.out.println((j + 1) + ". " + q.options[j]);
            }

            int answer;

            while (true) {
                System.out.print("Enter your answer (1-4): ");

                if (sc.hasNextInt()) {
                    answer = sc.nextInt();

                    if (answer >= 1 && answer <= 4) {
                        break;
                    }
                } else {
                    sc.next();
                }

                System.out.println("Invalid answer! Enter a number from 1 to 4.");
            }

            if (answer == q.correctAnswer) {
                score++;
            }
        }

        System.out.println("\n===== Quiz Result =====");
        System.out.println("Total Questions: " + questions.size());
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (questions.size() - score));
        System.out.println("Final Score: " + score + "/" + questions.size());

        sc.close();
    }
}