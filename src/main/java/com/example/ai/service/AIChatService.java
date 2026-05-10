
package com.example.ai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AIChatService {

    private final ChatClient chatClient;
    //private final VectorStore vectorStore;

    /*
    public AIChatService(ChatClient.Builder builder,
                         VectorStore vectorStore) {

        this.chatClient = builder.build();
         this.vectorStore = vectorStore;
    }
    */
    
    public AIChatService(ChatClient.Builder builder) {
		this.chatClient = builder.build();
	}

    public String ask(String question) {

//        List<Document> docs =
//                vectorStore.similaritySearch(question);

//        String context = docs.stream()
//                .map(Document::getText)
//                .collect(Collectors.joining("\n"));

        String prompt = String.format(
                "Use the context below to answer the question.\n\nContext:\n%s\n\nQuestion:\n%s",
//                context,
                question
        );

        return chatClient.prompt(prompt)
                .call()
                .content();
    }
}
