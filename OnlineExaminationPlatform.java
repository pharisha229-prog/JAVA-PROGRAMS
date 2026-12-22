
class Question {
    String questionText;
    final int maximumMarks;

    Question(String questionText, int maximumMarks) {
        this.questionText = questionText;
        this.maximumMarks = maximumMarks;
    }

    void evaluateAnswer(String answer) {
        System.out.println("Evaluation method not defined");
    }

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maximumMarks);
    }
}

class MultipleChoiceQuestion extends Question {
    String correctAnswer;

    MultipleChoiceQuestion(String questionText, int marks, String correctAnswer) {
        super(questionText, marks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    void evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct Answer!");
            System.out.println("Marks Obtained: " + maximumMarks);
        } else {
            System.out.println("Wrong Answer!");
            System.out.println("Marks Obtained: 0");
        }
    }
}

class DescriptiveQuestion extends Question {
    String expectedKeyword;

    DescriptiveQuestion(String questionText, int marks, String expectedKeyword) {
        super(questionText, marks);
        this.expectedKeyword = expectedKeyword;
    }

    @Override
    void evaluateAnswer(String answer) {
        if (answer.toLowerCase().contains(expectedKeyword.toLowerCase())) {
            System.out.println("Answer is acceptable!");
            System.out.println("Marks Obtained: " + maximumMarks);
        } else {
            System.out.println("Answer needs improvement!");
            System.out.println("Marks Obtained: 0");
        }
    }
}

public class OnlineExaminationPlatform {
    public static void main(String[] args) {

        MultipleChoiceQuestion mcq =
            new MultipleChoiceQuestion(
                "Which language is used for Java programming?",
                5,
                "Java"
            );

        DescriptiveQuestion descriptive =
            new DescriptiveQuestion(
                "Explain Object Oriented Programming.",
                10,
                "class"
            );

        System.out.println("MULTIPLE CHOICE QUESTION");
        mcq.displayQuestion();
        mcq.evaluateAnswer("Java");

        System.out.println();

        System.out.println("DESCRIPTIVE QUESTION");
        descriptive.displayQuestion();
        descriptive.evaluateAnswer(
            "Object Oriented Programming uses classes and objects."
        );
    }
}

