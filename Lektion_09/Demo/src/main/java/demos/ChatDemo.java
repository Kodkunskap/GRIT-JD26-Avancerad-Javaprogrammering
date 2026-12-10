package demos;


import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;

public class ChatDemo {

    public void demo(Provider provider) {

        // Create a chat model
        ChatModel model = ModelFactory.chatModel(provider);

        // Variant 1: String in, String out
        String answer = model.chat("Explain what an LLM is in one sentence.");
        System.out.println(provider + ": " + answer);

        // Variant 2: message with roles and metadata
        ChatResponse response = model.chat(
                SystemMessage.from("You always answer briefly and you do not guess."),
                UserMessage.from("Name three things AI can be used for in a Java project.")
        );
        System.out.println(provider + ": " + response.aiMessage().text());
        System.out.println("Tokens: " + response.tokenUsage());
        System.out.printf("Avslutsorsak: " + response.finishReason());
    }

}
