import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Quiz {
    Scanner sc = new Scanner(System.in);

    public void logic() {
        System.out.print("Enter your username: ");
        String username = sc.nextLine();

        int correctAnsCount = 0;
        int wrongAnsCount = 0;

        Map<String, Character> questions = new HashMap<>();
        questions.put("Which statement is true about Java?\n A. Java is sequence-dependent\n B. Java is code dependent\n " +
                "C. Java is platform-dependent\n D. Java is platform-independent", 'D');
        questions.put("What is the extension of Java files?\n A. .txt\n B. .pdf\n C. .sql\n D. .java", 'D');
        questions.put("Who invented Java Programming?\n A. Guido van Rossum\n B. James Gosling\n " +
                "C. Dennis Ritchie\n D. Bjarne Stroustrup",'B');
        questions.put("Which one of the following is not a Java feature?\n A. Object-oriented\n B. Use of pointers\n" +
                " C. Portable\n D. Dynamic and Extensible",'B');
        questions.put("Which of these cannot be used for a variable name in Java?\n A. identifier & keyword\n B. identifier\n" +
                " C. Keyword\n D. none of the mentioned",'B');
        for (Map.Entry<String, Character> entry : questions.entrySet()) {
            System.out.println(entry.getKey());
            System.out.print("Enter Your Answer: ");
            char ans = sc.next().charAt(0);

            if (Character.toUpperCase(ans) == entry.getValue()) {
                System.out.println("Correct!");
                correctAnsCount++;
            } else {
                System.out.println("Wrong!");
                wrongAnsCount++;
            }
        }

        int percentage = (100 * correctAnsCount) / questions.size();
        System.out.println("\n--- Result ---");
        System.out.println("Correct Answers: " + correctAnsCount);
        System.out.println("Wrong Answers: " + wrongAnsCount);
        System.out.println("Percentage: " + percentage + "%");


        QuizResultDAO quizResultDAO = new QuizResultDAO();
        quizResultDAO.saveQuizResult(username, correctAnsCount, wrongAnsCount, percentage);
    }
}
