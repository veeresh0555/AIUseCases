package com.walk.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class RagServiceImpl implements RagService {

	private final VectorStore vectorStore;
	private final ChatClient chatClient;

	public RagServiceImpl(VectorStore vectorStore, ChatClient.Builder builder) {

		this.vectorStore = vectorStore;
		this.chatClient = builder.build();
	}

	@Override
	public String askQuestion(String question) {
		List<Document> similarDocuments = vectorStore
				.similaritySearch(SearchRequest.builder().query(question).topK(5).build());

		StringBuilder context = new StringBuilder();

		for (Document doc : similarDocuments) {
			context.append(doc.getText()).append("");
		}

		String prompt = """
				Answer the question only from the provided context.

				Context:
				%s

				Question:
				%s
				""".formatted(context, question);

		return chatClient.prompt().user(prompt).call().content();
	}

	@Override
	public String getContext(String question) {
		List<Document> docs = vectorStore.similaritySearch(SearchRequest.builder().query(question).topK(5).build());

		return docs.stream().map(Document::getText).collect(Collectors.joining("\n"));
	}

}
