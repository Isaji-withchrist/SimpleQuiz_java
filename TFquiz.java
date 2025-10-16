import java.util.Scanner;
public class TFquiz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Stored questions and answers in array
        String[] questions = {
            "1. Java is an OOP language. (true/false)",
            "2. The 'boolean' data type can only store 'true' or 'false'. (true/false)",
            "3. Water boils at 50 degrees celsius. (true/false)",
            "4. The Earth revolves around the Sun. (true/false)"
            };
            boolean[] answers = { true, true, false, true};
            //iteration
            for (int i=0; i < questions.length; i++) {
                System.out.println(questions[i]);
                System.out.println("Your answer: ");
                String userInput = scanner.nextLine().toLowerCase();

                boolean userAnswer;
                if (userInput.equals("true")) {
                    userAnswer = true;
                }else if(userInput.equals("false")) {
                    userAnswer = false;
                }else {
                    System.out.println("Invalid input! Please type 'true' or 'false'.\n");
                    i--;//for repeating questions
                    continue;
                }
                //to check if user's answer is correct
                if (userAnswer == answers[i]) {
                    System.out.println("Correct!\n");
                } else {
                    System.out.println("Incorrect!\n");
                }
            }
            //to end quiz
            System.out.println("Quiz completed!");
            scanner.close();
    }
}