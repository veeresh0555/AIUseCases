package com.walk.service;

import com.walk.model.Employee;

import reactor.core.publisher.Flux;

public interface OpenAiService {

	public String askAi(String message);

	public String generateEmail(String name, String topic);

	public Employee generateEmployee();

	public Flux<String> streamResponse(String prompt);

	public String ask(String question);

}
