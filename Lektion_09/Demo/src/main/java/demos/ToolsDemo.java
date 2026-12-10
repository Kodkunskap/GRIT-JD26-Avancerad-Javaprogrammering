package demos;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.service.AiServices;

import java.time.LocalDate;
import java.util.Map;

/**
 * Demo 6: Verktyg (tools / function calling).
 *
 * Modellen kan inte räkna säkert, inte veta dagens datum och inte läsa vår databas.
 * Men den kan BE OSS anropa en Java-metod. LangChain4j beskriver metoderna
 * för modellen, kör dem när modellen ber om det och skickar tillbaka resultatet.
 *
 * Kräver en modell som stöder tools, t.ex. llama3.2 eller qwen2.5 i Ollama.
 *
 * @P ger parametern ett namn och en beskrivning som modellen ser. Utan namn
 * ser modellen bara "arg0" (om koden inte kompileras med -parameters).
 */
public class ToolsDemo {

    static class CourseTools {

        private final Map<Integer, String> lessons = Map.of(
                6, "Threads and concurrency",
                7, "HTTP clients and JSON",
                8, "Spring Boot",
                9, "LangChain4j and the Stream API",
                10, "Firebase");

        @Tool("Returns today's date")
        String today() {
            System.out.println("  [verktyg] today()");
            return LocalDate.now().toString();
        }

        @Tool("Returns the topic of a given lesson in the Advanced Java course")
        String lessonTopic(@P(name = "lesson", value = "the lesson number") int lesson) {
            System.out.println("  [verktyg] lessonTopic(" + lesson + ")");
            return lessons.getOrDefault(lesson, "Unknown lesson");
        }

        @Tool("Multiplies two numbers")
        double multiply(@P(name = "a", value = "the first number") double a,
                        @P(name = "b", value = "the second number") double b) {
            System.out.println("  [verktyg] multiply(" + a + ", " + b + ")");
            return a * b;
        }
    }

    interface Assistant {
        String chat(String message);
    }

    public void demo(Provider provider) {
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(ModelFactory.chatModel(provider))
                .tools(new CourseTools())
                .chatMemory(MessageWindowChatMemory.withMaxMessages(20))
                .build();

        System.out.println(assistant.chat("What is the date today?"));
        System.out.println(assistant.chat("What is lesson 9 about?"));
        System.out.println(assistant.chat("What is 1234.5 times 6789?"));
    }
}
