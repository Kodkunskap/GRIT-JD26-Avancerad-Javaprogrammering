package demos;

import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.model.anthropic.AnthropicStreamingChatModel;
import dev.langchain4j.model.chat.Capability;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.model.ollama.OllamaStreamingChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;

import java.time.Duration;

public class ModelFactory {

    private static Duration timeout = Duration.ofMinutes(3);

    public static ChatModel chatModel(Provider provider) {
        return switch (provider) {
            case OLLAMA -> OllamaChatModel.builder()
                    .baseUrl(env("OLLAMA_BASE_URL", "http://localhost:11434"))
                    .modelName(env("OLLAMA_MODEL_NAME", "llama3.2"))
                    .temperature(0.2)
                    .timeout(timeout)
                    .supportedCapabilities(Capability.RESPONSE_FORMAT_JSON_SCHEMA)
                    .build();
            case OPENAI -> OpenAiChatModel.builder()
                    .apiKey(requireEnv("OPENAI_API_KEY"))
                    .modelName(env("OPENAI_MODEL_NAME", "gpt-4o-mini"))
                    .timeout(timeout)
                    .build();
            case ANTHROPIC -> AnthropicChatModel.builder()
                    .apiKey(requireEnv("ANTHROPIC_API_KEY"))
                    .modelName(env("ANTHROPIC_MODEL_NAME", "claude-haiku-5-5"))
                    .timeout(timeout)
                    .build();
        };
    }

    public static StreamingChatModel streamingChatModel(Provider provider) {
        return switch(provider) {
            case OLLAMA -> OllamaStreamingChatModel.builder()
                    .baseUrl(env("OLLAMA_BASE_URL", "http://localhost:11434"))
                    .modelName(env("OLLAMA_MODEL_NAME", "llama3.2"))
                    .temperature(0.2)
                    .timeout(timeout)
                    .build();
            case OPENAI -> OpenAiStreamingChatModel.builder()
                    .apiKey(requireEnv("OPENAI_API_KEY"))
                    .modelName(env("OPENAI_MODEL_NAME", "gpt-4o-mini"))
                    .timeout(timeout)
                    .build();
            case ANTHROPIC -> AnthropicStreamingChatModel.builder()
                    .apiKey(requireEnv("ANTHROPIC_API_KEY"))
                    .modelName(env("ANTHROPIC_MODEL_NAME", "claude-haiku-5-5"))
                    .timeout(timeout)
                    .build();
        };
    }

    public static EmbeddingModel embeddingModel(Provider provider) {
        if (provider != Provider.OLLAMA) {
            throw new IllegalArgumentException("Only OLLAMA is allowed for embedding models");
        }

        return OllamaEmbeddingModel.builder()
                .baseUrl(env("OLLAMA_BASE_URL", "http://localhost:11434"))
                .modelName(env("OLLAMA_EMBED_MODEL", "nomic-embed-text"))
                .timeout(Duration.ofMinutes(3))
                .build();
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        if(value == null || value.isBlank()) {
            return defaultValue;
        }
        return value;
    }

    private static String requireEnv(String name) {
        String value = System.getenv(name);
        if(value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing required environment variable " + name);
        }
        return value;
    }

}
