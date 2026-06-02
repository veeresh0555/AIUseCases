package com.walk.service;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

@Service
public class DocumentLoaderServiceImpl implements DocumentLoaderService{

	 private final VectorStore vectorStore;

	    public DocumentLoaderServiceImpl(VectorStore vectorStore) {
	        this.vectorStore = vectorStore;
	    }
	
	    @Override
	    public void loadDocuments() {

	        TextReader textReader = new TextReader(
	                new ClassPathResource("docs/company-policy.txt")
	        );

	        List<Document> documents = textReader.get();

	        TokenTextSplitter splitter = new TokenTextSplitter();

	        List<Document> splitDocuments = splitter.apply(documents);

	        vectorStore.add(splitDocuments);

	        System.out.println("Documents loaded into vector database");
	    }
	
}
