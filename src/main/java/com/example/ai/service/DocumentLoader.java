package com.example.ai.service;

// import jakarta.annotation.PostConstruct;
// import org.springframework.ai.document.Document;
// import org.springframework.ai.vectorstore.VectorStore;
// import org.springframework.stereotype.Service;
//
// import java.util.List;
//
// //Commenting as Vector store is not available in my local postgres 18 version
//
// @Service
// public class DocumentLoader {
//
//     private final VectorStore vectorStore;
//
//     public DocumentLoader(VectorStore vectorStore) {
//         this.vectorStore = vectorStore;
//     }
//
//     @PostConstruct
//     public void loadDocuments() {
//
//         List<Document> docs = List.of(
//                 new Document("Spring AI supports Retrieval Augmented Generation."),
//                 new Document("MCP enables external tool calling."),
//                 new Document("JWT is used for authentication.")
//         );
//
//         vectorStore.add(docs);
//     }
// }