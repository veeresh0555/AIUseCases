package com.walk.service;

import java.io.InputStream;
import java.util.List;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

@Service
public class PdfLoaderServiceImpl implements PdfLoaderService {

	private final VectorStore vectorStore;

	public PdfLoaderServiceImpl(VectorStore vectorStore) {
		this.vectorStore = vectorStore;
	}

	@Override
	public void loadPdf() throws Exception {

		InputStream inputStream = new ClassPathResource("docs/sample.pdf").getInputStream();

		//PDDocument pdfDocument = PDDocument.(inputStream);
		PDDocument pdfDocument = Loader.loadPDF(inputStream.readAllBytes());

		PDFTextStripper stripper = new PDFTextStripper();

		String text = stripper.getText(pdfDocument);

		Document document = new Document(text);

		TokenTextSplitter splitter = new TokenTextSplitter();

		List<Document> chunks = splitter.apply(List.of(document));

		vectorStore.add(chunks);

		pdfDocument.close();

	}

}
