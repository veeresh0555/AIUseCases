package com.walk.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.walk.model.Employee;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class OpenAiServiceImpl implements OpenAiService {

	@Autowired
	private RouterService router;

	@Autowired
	private RagService ragService;

	@Autowired
	private SqlAgentService sqlAgent;

	@Autowired
	private ChatClient chatClient;

	public OpenAiServiceImpl(RouterService router, RagService ragService, SqlAgentService sqlAgent,
			ChatClient.Builder builder) {

		this.router = router;
		this.ragService = ragService;
		this.sqlAgent = sqlAgent;
		this.chatClient = builder.build();
	}

	@Override
	public String askAi(String prompt) {
		return chatClient.prompt().user(prompt).call().content();
	}

	@Override
	public String ask(String question) {

		String context;

		if (router.useSql(question)) {

			context = sqlAgent.executeQuestion(question);

		} else {

			context = ragService.getContext(question);
		}

		String prompt = """
				Use the context below
				to answer the question.

				Context:
				%s

				Question:
				%s
				""".formatted(context, question);

		return chatClient.prompt().user(prompt).call().content();
	}

	@Override
	public String generateEmail(String name, String topic) {
		String prompt = """
				Write a professional email.

				Name: %s
				Topic: %s
				""".formatted(name, topic);

		return chatClient.prompt().user(prompt).call().content();
	}

	@Override
	public Employee generateEmployee() {
		return chatClient.prompt().user("Generate a software engineer employee profile").call().entity(Employee.class);
	}

	@Override
	public Flux<String> streamResponse(String prompt) {
		return chatClient.prompt().user(prompt).stream().content();
	}

}