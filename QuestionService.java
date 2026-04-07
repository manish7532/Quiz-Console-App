import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];
    String[] choice = new String[5];

    public QuestionService() {
        questions[0] = new Question(
            1,
            "What is the size of an int in Java?",
            "2 bytes",
            "4 bytes",
            "8 bytes",
            "16 bytes",
            "4 bytes"
        );
        questions[1] = new Question(
            2,
            "Which keyword is used to define a constant in Java?",
            "const",
            "final",
            "static",
            "volatile",
            "final"
        );
        questions[2] = new Question(
            3,
            "Which of these is not a Java keyword?",
            "static",
            "try",
            "false",
            "main",
            "main"
        );
        questions[3] = new Question(
            4,
            "What is the default value of a boolean variable in Java?",
            "true",
            "false",
            "0",
            "null",
            "false"
        );
        questions[4] = new Question(
            5,
            "Which access modifier makes a member accessible only within its own class?",
            "public",
            "protected",
            "private",
            "default",
            "private"
        );
    }

    public void playQuiz() {
        int i = 0;
        try (Scanner sc = new Scanner(System.in)) {
            for (Question q : questions) {
                System.out.println("Question no: " + q.getId());
                System.out.println(q.getQuestion());
                System.out.println(q.getOpt1());
                System.out.println(q.getOpt2());
                System.out.println(q.getOpt3());
                System.out.println(q.getOpt4());
                choice[i] = sc.nextLine();
                i++;
            }
            sc.close();
            for (String c : choice) {
                System.out.println(c);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void printScore() {
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            String ans = questions[i].getAns();
            String userAns = choice[i];
            if (ans.equals(userAns)) score++;
        }
        System.out.println("Your Score is: " + score);
    }
}
