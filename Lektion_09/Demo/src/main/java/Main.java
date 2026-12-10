import demos.ChatDemo;
import demos.Provider;
import demos.StreamingDemo;
import dev.langchain4j.model.chat.StreamingChatModel;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Provider provider = Provider.valueOf(
                System.getenv().getOrDefault("LLM_PROVIDER", "OLLAMA").toUpperCase()
        );
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("""
                    
                    === Lektion 9 - Demo (leverantör: %s) === 
                    1. ChatModel
                    2. StreamingChatModel
                    
                    0. Avsluta
                    """.formatted(provider));
            System.out.print("Demo: ");
            String input = scanner.nextLine().trim();
            try {
                switch (input) {
                    case "1" -> new ChatDemo().demo(provider);
                    case "2" -> new StreamingDemo().demo(provider);

                    case "0" -> {
                        return;     // Avsluta programmet
                    }
                    default -> System.out.println("Ogiltigt val! Försök igen!");
                }
            } catch (Exception ex) {
                System.out.printf("Något gick fel: " + ex.getMessage());
            }
        }



    }

}
