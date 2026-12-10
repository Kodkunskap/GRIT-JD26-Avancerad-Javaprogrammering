package demos;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;

import java.util.Scanner;

/**
 * Demo 3: Chattminne.
 *
 * En LLM är tillståndslös - den minns ingenting mellan anrop. Vill vi ha en
 * konversation måste vi skicka med historiken varje gång. Det sköter ChatMemory.
 */
public class MemoryDemo {

    interface Assistant {
        String chat(String message);
    }

    public void demo(Provider provider, Scanner sc) {
        ChatModel model = ModelFactory.chatModel(provider);

        System.out.println("--- Utan minne ---");
        System.out.println(model.chat("Hi! My name is Martin and I teach Java."));
        System.out.println(model.chat("What is my name?"));   // Modellen vet inte

        System.out.println("\n--- Med minne ---");
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))  // Sparar de 10 senaste meddelandena
                .build();

        System.out.println(assistant.chat("Hi! My name is Martin and I teach Java."));
        System.out.println(assistant.chat("What is my name?"));   // Nu fungerar det

        System.out.println("\nChatta vidare själv på engelska (skriv 'exit' för att avsluta):");
        while (true) {
            System.out.print("> ");
            String input = sc.nextLine();
            if (input.isBlank() || input.equalsIgnoreCase("exit")) {
                break;
            }
            System.out.println(assistant.chat(input));
        }
    }
}
