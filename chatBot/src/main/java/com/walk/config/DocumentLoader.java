package com.walk.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DocumentLoader implements CommandLineRunner {

	private final VectorStore vectorStore;

	@Override
	public void run(String... args) throws Exception {
		List<Document> allDocuments = new ArrayList<>();
		/*
		 * Resource[] resources = { new ClassPathResource("docs/company-policy.txt"),
		 * new ClassPathResource("docs/knowledge.txt") // new
		 * ClassPathResource("docs/leave-policy.pdf") };
		 */
		Resource[] resources =
		        new org.springframework.core.io.support.PathMatchingResourcePatternResolver()
		                .getResources("classpath:docs/*");
		
		TokenTextSplitter splitter = new TokenTextSplitter();
		for (Resource resource : resources) {
			String fileName = resource.getFilename();
			String content;

			if (fileName.endsWith(".pdf")) {
				content = extractPdfText(resource);
			} else {
				content = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
			}

			List<Document> chunks = splitter.split(List.of(new Document(content)));

			allDocuments.addAll(chunks);
			System.out.println("Loaded: " + fileName);
		}

		vectorStore.add(allDocuments);

		System.out.println("Successfully loaded " + allDocuments.size() + " document chunks into PGVector");
	}

	private String extractPdfText(Resource resource) throws IOException {

		try (PDDocument pdf = Loader.loadPDF(resource.getInputStream().readAllBytes())) {

			PDFTextStripper stripper = new PDFTextStripper();

			return stripper.getText(pdf);
		}
	}

}