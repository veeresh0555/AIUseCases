package com.walk.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.walk.dto.ChatRequest;
import com.walk.dto.ChatResponse;
import com.walk.model.Employee;
import com.walk.service.OpenAiService;

import jakarta.validation.Valid;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/ai/ai")
public class AiController {

	@Autowired
	private OpenAiService openAiService;

	// Basic Chat API
	@PostMapping("/chat")
	public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
		String response = openAiService.askAi(request.getMessage());
		return new ChatResponse(response);
	}
	
	 // Email Generation API
    @GetMapping("/email")
    public ChatResponse generateEmail(
            @RequestParam String name,
            @RequestParam String topic
    ) {

        String response = openAiService.generateEmail(name, topic);

        return new ChatResponse(response);
    }

    // Structured JSON API
    @GetMapping("/employee")
    public Employee employee() {
        return openAiService.generateEmployee();
    }
    
    @GetMapping(value = "/chat", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestParam String prompt) {
        return openAiService.streamResponse(prompt);
    }
	
	

}
