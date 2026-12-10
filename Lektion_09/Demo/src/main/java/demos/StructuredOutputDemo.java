package demos;

import demos.model.Person;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.UserMessage;

public class StructuredOutputDemo {

    interface Extract {

        @UserMessage("Extract the details about the person in the text: {{it}}")
        Person extract(String text);

        @UserMessage("What is the sentiment of the following course evaluation? {{it}}")
        Sentiment sentiment(String text);

    }

    enum Sentiment { POSITIVE, NEUTRAL, NEGATIVE }

    public void demo(Provider provider) {

        Extract extractor = AiServices.create(
                Extract.class,
                ModelFactory.chatModel(provider)
        );

        // Test extact text

        String text = """
                Anna Svensson is 29 years old and lives in Malmö. She has worked
                as a developer for five years and knows Java, Spring Boot and
                Docker. She is also Skånks champion in Jujitsu. 
                """;

        Person person = extractor.extract(text);
        System.out.println(person);

        // Test extract sentiment
        String comment = "Great course, but the pace was a bit too fast at the end.";
        Sentiment sentiment = extractor.sentiment(comment);
        System.out.println("Sentiment: " + sentiment);

    }

}
