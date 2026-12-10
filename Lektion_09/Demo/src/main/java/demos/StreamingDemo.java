package demos;

import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.chat.response.StreamingChatResponseHandler;

import java.util.Scanner;
import java.util.concurrent.CompletableFuture;

public class StreamingDemo {

    public void demo(Provider provider) {

        StreamingChatModel model = ModelFactory.streamingChatModel(provider);
        CompletableFuture<ChatResponse> done = new CompletableFuture<>();

        System.out.print("Prompt: ");
        String prompt = new Scanner(System.in).nextLine();

        model.chat(
            prompt,     // "Write a short poem about Java and coffee"
            new StreamingChatResponseHandler() {
                @Override
                public void onPartialResponse(String partialResponse) {
                    System.out.print(partialResponse);
                }
                @Override
                public void onCompleteResponse(ChatResponse chatResponse) {
                    done.complete(chatResponse);
                }
                @Override
                public void onError(Throwable throwable) {
                    done.completeExceptionally(throwable);
                }
            }
        );

        ChatResponse response = done.join();
        System.out.println("");
        System.out.println("Tokens: " + response.tokenUsage());
    }

}
