import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;
import org.json.JSONArray;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to the Trivia Game!");

        int category = getCategory(input);

        String difficulty = getDifficulty(input);

        int amount = 0;

        while (amount < 1 || amount > 20) {
            System.out.print("How many questions would you like? ");
            amount = input.nextInt();

            if (amount < 1 || amount > 20) {
                System.out.println(
                    "Please choose between 1 and 20 questions.");
            }
        }

        String url = "https://opentdb.com/api.php?amount="
                + amount + "&category=" + category
                + "&difficulty=" + difficulty
                + "&type=multiple";

        input.nextLine();

        getTriviaResponse(url, input);

        input.close();
    }

    // Gets the user's category selection
    public static int getCategory(Scanner input) {

        System.out.println("\nChoose a category:");
        System.out.println("1. General Knowledge");
        System.out.println("2. Entertainment: Books");
        System.out.println("3. Entertainment: Film");
        System.out.println("4. Entertainment: Music");
        System.out.println("5. Entertainment: Musicals & Theatres");
        System.out.println("6. Entertainment: Television");
        System.out.println("7. Entertainment: Video Games");
        System.out.println("8. Entertainment: Board Games");
        System.out.println("9. Science & Nature");
        System.out.println("10. Science: Computers");
        System.out.println("11. Science: Mathematics");
        System.out.println("12. Mythology");
        System.out.println("13. Sports");
        System.out.println("14. Geography");
        System.out.println("15. History");
        System.out.println("16. Politics");
        System.out.println("17. Art");
        System.out.println("18. Celebrities");
        System.out.println("19. Animals");
        System.out.println("20. Vehicles");
        System.out.println("21. Entertainment: Comics");
        System.out.println("22. Science: Gadgets");
        System.out.println("23. Entertainment: Japanese Anime & Manga");
        System.out.println("24. Entertainment: Cartoon & Animations");

        int categoryChoice = 0;

        while (categoryChoice < 1 || categoryChoice > 24) {
            System.out.print("Enter your category (1-24): ");
            categoryChoice = input.nextInt();

            if (categoryChoice < 1 || categoryChoice > 24) {
                System.out.println("Please choose a number between 1 and 24.");
            }
        }

        int category = 0;

        if (categoryChoice == 1) {
            category = 9;
        } else if (categoryChoice == 2) {
            category = 10;
        } else if (categoryChoice == 3) {
            category = 11;
        } else if (categoryChoice == 4) {
            category = 12;
        } else if (categoryChoice == 5) {
            category = 13;
        } else if (categoryChoice == 6) {
            category = 14;
        } else if (categoryChoice == 7) {
            category = 15;
        } else if (categoryChoice == 8) {
            category = 16;
        } else if (categoryChoice == 9) {
            category = 17;
        } else if (categoryChoice == 10) {
            category = 18;
        } else if (categoryChoice == 11) {
            category = 19;
        } else if (categoryChoice == 12) {
            category = 20;
        } else if (categoryChoice == 13) {
            category = 21;
        } else if (categoryChoice == 14) {
            category = 22;
        } else if (categoryChoice == 15) {
            category = 23;
        } else if (categoryChoice == 16) {
            category = 24;
        } else if (categoryChoice == 17) {
            category = 25;
        } else if (categoryChoice == 18) {
            category = 26;
        } else if (categoryChoice == 19) {
            category = 27;
        } else if (categoryChoice == 20) {
            category = 28;
        } else if (categoryChoice == 21) {
            category = 29;
        } else if (categoryChoice == 22) {
            category = 30;
        } else if (categoryChoice == 23) {
            category = 31;
        } else if (categoryChoice == 24) {
            category = 32;
        }

        return category;
    }

    // Gets the user's difficulty selection
    public static String getDifficulty(Scanner input) {

        System.out.println("\nChoose a difficulty:");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");

        int difficultyChoice = 0;

        while (difficultyChoice < 1 || difficultyChoice > 3) {
            System.out.print("Enter difficulty (1-3): ");
            difficultyChoice = input.nextInt();

            if (difficultyChoice < 1 || difficultyChoice > 3) {
                System.out.println("Please choose 1, 2, or 3.");
            }
        }

        String difficulty = "";

        if (difficultyChoice == 1) {
            difficulty = "easy";
        } else if (difficultyChoice == 2) {
            difficulty = "medium";
        } else if (difficultyChoice == 3) {
            difficulty = "hard";
        }

        System.out.println();

        return difficulty;
    }

    // Retrieves and processes trivia questions
    public static void getTriviaResponse(String url, Scanner input) throws IOException, InterruptedException {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {

            JSONObject json = new JSONObject(response.body());

            int responseCode = json.getInt("response_code");

            if (responseCode != 0) {
                System.out.println("Unable to retrieve trivia questions.");

                if (responseCode == 1) {
                    System.out.println("Not enough questions available for that category and difficulty.");
                } else if (responseCode == 2) {
                    System.out.println("Invalid API parameters.");
                } else {
                    System.out.println("API error code: " + responseCode);
                }

                return;
            }

            JSONArray questions = json.getJSONArray("results");

            int score = 0;

            System.out.println("Number of questions received: " + questions.length());

            for (int i = 0; i < questions.length(); i++) {

                JSONObject question = questions.getJSONObject(i);

                String questionText = cleanText(question.getString("question"));

                String correctAnswer = cleanText(question.getString("correct_answer"));

                JSONArray incorrectAnswers = question.getJSONArray("incorrect_answers");

                ArrayList<String> answers = new ArrayList<>();

                answers.add(correctAnswer);

                for (int j = 0; j < incorrectAnswers.length(); j++) {
                    answers.add(cleanText(incorrectAnswers.getString(j)));
                }

                Collections.shuffle(answers);

                System.out.println();
                System.out.println("Question " + (i + 1) + ":");
                System.out.println(questionText);

                System.out.println("A. " + answers.get(0));
                System.out.println("B. " + answers.get(1));
                System.out.println("C. " + answers.get(2));
                System.out.println("D. " + answers.get(3));

                String userAnswer = "";

                while (!userAnswer.equals("A") && !userAnswer.equals("B") && !userAnswer.equals("C") && !userAnswer.equals("D")) {

                    System.out.print("Your answer (A-D): ");
                    userAnswer = input.nextLine().trim().toUpperCase();

                    if (!userAnswer.equals("A") && !userAnswer.equals("B") && !userAnswer.equals("C") && !userAnswer.equals("D")) {
                        System.out.println("Please enter A, B, C, or D.");
                    }
                }

                int answerIndex = userAnswer.charAt(0) - 'A';

                if (answers.get(answerIndex).equals(correctAnswer)) {
                    System.out.println("Correct!");
                    score++;
                } else {
                    System.out.println("Incorrect!");
                    System.out.println("Correct answer: " + correctAnswer);
                }
            }

            System.out.println();
            System.out.println("Trivia Game Complete!");
            System.out.println("Your score: " + score + " out of " + questions.length());

            double percentage =
                    (double) score / questions.length() * 100;

            System.out.printf("Your percentage: %.1f%%%n", percentage);

        } else {
            System.out.println("Request failed. Status code: " + response.statusCode());
        }
    }

    // Cleans up HTML characters in the API response
    public static String cleanText(String text) {

        text = text.replace("&quot;", "\"");
        text = text.replace("&#039;", "'");
        text = text.replace("&amp;", "&");
        text = text.replace("&lt;", "<");
        text = text.replace("&gt;", ">");

        return text;
    }
}
