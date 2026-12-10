package demos;

import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

/**
 * Demo 4: AI Services.
 *
 * Vi beskriver VAD vi vill ha som ett vanligt Java-interface med annoteringar.
 * LangChain4j skapar en implementation (en dynamisk proxy) som bygger prompten,
 * anropar modellen och returnerar svaret.
 */
public class AiServiceDemo {

    @SystemMessage("""
            You are a patient Java teacher for beginners.
            Always answer in at most three sentences.
            """)
    interface JavaTutor {

        @UserMessage("Explain {{topic}} using an everyday example.")
        String explain(@V("topic") String topic);

        @UserMessage("Translate the following text into {{language}}: {{text}}")
        String translate(@V("text") String text, @V("language") String language);
    }

    public void demo(Provider provider) {
        JavaTutor tutor = AiServices.create(JavaTutor.class, ModelFactory.chatModel(provider));

        System.out.println(tutor.explain("interface"));
        System.out.println();
        System.out.println(tutor.explain("threads"));
        System.out.println();
        System.out.println(tutor.translate("Streams make code more readable", "Swedish"));
    }
}
