package demos;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

import java.util.List;

public class RAGDemo {

    @SystemMessage("Answer only based on the information you are given. If you do not know, say so.")
    interface CourseAssistant {
        String answer(String question);
    }

    public void demo(Provider provider) {

        List<TextSegment> documents = List.of(
                TextSegment.from("The Advanced Java Programming course consists of ten lessons."),
                TextSegment.from("The examination consists of an individual assignment and a group assignment."),
                TextSegment.from("The group assignment is called the Sorting Arena and compares different sorting algorithms."),
                TextSegment.from("The deadline for the individual assignment is Friday of week 50."),
                TextSegment.from("The teacher can be reached via email or phone and normally replies withing 24 hours.")
        );

        // 1. Indexera
        EmbeddingModel embeddingModel = ModelFactory.embeddingModel(provider);
        EmbeddingStore<TextSegment> store = new InMemoryEmbeddingStore<>();
        List<Embedding> embeddings = embeddingModel.embedAll(documents).content();
        store.addAll(embeddings, documents);        // Felet (2) var här - jag glömde lägga till documents
        System.out.println("Indexerade " + documents.size() + " textbitar (vekotorlängd: " + embeddings.getFirst().dimension() + ")" );

        // 2. Sökning sköts av en Content Retriever
        ContentRetriever contentRetriever = EmbeddingStoreContentRetriever.builder()
                .embeddingStore(store)
                .embeddingModel(embeddingModel)
                .maxResults(2)
                .minScore(0.5)
                .build();

        // 3. Assistent för att hämta text info
        CourseAssistant assistant = AiServices.builder(CourseAssistant.class)
                .chatModel(ModelFactory.chatModel(provider))
                .contentRetriever(contentRetriever)
                .build();

        ask(assistant, "What is the group assignment called and what is it about?");
        ask(assistant, "When is the individual assignment due?");
        ask(assistant, "Who won the 1958 FIFA World Cup?");
    }

    private void ask(CourseAssistant assistant, String question) {
        System.out.printf("Fråga: %s\n", question);
        System.out.printf("Svar: %s\n", assistant.answer(question));
    }

}
