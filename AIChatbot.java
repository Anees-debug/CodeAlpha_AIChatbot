import java.util.Scanner;
public class AIChatbot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String input;

        System.out.println("================================");
        System.out.println("       WELCOME TO AI CHATBOT");
        System.out.println("================================");

        System.out.println("Bot: Hello! I am your AI Chatbot.");
        System.out.println("Bot: You can ask me simple questions.");
        System.out.println("Bot: Type 'bye' to exit.");

        while (true) {

            System.out.print("\nYou: ");
            input = sc.nextLine().toLowerCase().trim();

            if (input.equals("hello") || input.equals("hi")) {

                System.out.println("Bot: Hello! How can I help you?");

            } else if (input.contains("your name")) {

                System.out.println("Bot: My name is Java AI Chatbot.");

            } else if (input.contains("how are you")) {

                System.out.println("Bot: I am doing great! Thank you.");

            } else if (input.contains("what is java")) {

                System.out.println("Bot: Java is an object-oriented programming language.");

            } else if (input.contains("what is ai")) {

                System.out.println("Bot: AI stands for Artificial Intelligence.");

            } else if (input.contains("who created you")) {

                System.out.println("Bot: I was created using Java programming.");

            } else if (input.contains("thank")) {

                System.out.println("Bot: You're welcome!");

            } else if (input.contains("help")) {

                System.out.println("Bot: You can ask about Java, AI, or my name.");

            } else if (input.equals("bye") || input.equals("exit")) {

                System.out.println("Bot: Goodbye! Have a nice day.");
                break;

            } else {

                System.out.println("Bot: Sorry, I don't understand that question.");

            }
        }

        sc.close();
    }
}