package com.walk.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WalkAiConfiguration {

	@Bean
    @Primary
	public ChatClient chatClient(@Qualifier("openAiChatModel") ChatModel chatModel) {

		return ChatClient.builder(chatModel).build();
	}

	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**").allowedOrigins("http://localhost:5173")
						.allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS").allowedHeaders("*");
			}
		};
	}

	/*
	 * @Bean CommandLineRunner ingest(VectorStore vectorStore,
	 * 
	 * @Value("classpath:docs/knowledge.txt") Resource resource) {
	 * 
	 * return args -> {
	 * 
	 * TextReader reader = new TextReader(resource);
	 * 
	 * List<Document> docs = reader.get();
	 * 
	 * List<Document> chunks = new TokenTextSplitter() .split(docs);
	 * 
	 * vectorStore.add(chunks); }; }
	 */

}
