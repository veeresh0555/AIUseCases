package com.walk.controller;

import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.walk.exception.AiServiceException;
import com.walk.exception.ApiResponse;
import com.walk.service.OpenAiService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/ai")
public class WalkAiChatController {

	private final ChatClient chatClient;

	@Autowired
	private OpenAiService openAiService;

	public WalkAiChatController(ChatClient.Builder builder, OpenAiService openAiService) {
		this.chatClient = builder.build();
		this.openAiService = openAiService;
	}


	@GetMapping("/aiGeneration")
	public ResponseEntity<?> getPromptGeneration(@RequestParam String question) {

		try {
			String response = chatClient.prompt().user(question).call().content();

			return ResponseEntity.ok(new ApiResponse<>(true, response, null, System.currentTimeMillis()));
		} catch (Exception ex) {
			throw new AiServiceException("AI service failed: " + ex.getMessage(), ex);
		}
	}

	@GetMapping("/ask")
	public ResponseEntity<?> ask(@RequestParam String question) {
		try {
			String response = openAiService.ask(question);

			return ResponseEntity.ok(new ApiResponse<>(true, response, null, System.currentTimeMillis()));

		} catch (Exception ex) {
			throw new AiServiceException("AI service failed: " + ex.getMessage(), ex);
		}

	}

	@GetMapping("/debug/dns")
	public String checkDns() throws Exception {
		try {
			InetAddress[] addresses = InetAddress.getAllByName("api.groq.com");
			StringBuilder sb = new StringBuilder();

			for (InetAddress addr : addresses) {
				sb.append(addr.getHostAddress()).append("\n");
			}

			return sb.toString();

		} catch (Exception e) {
			return "DNS FAILED: " + e.getMessage();
		}
	}

	@GetMapping("/debug/groq")
	public String testGroq() {
		try {
			URL url = new URL("https://api.groq.com");
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("GET");
			conn.setConnectTimeout(3000);

			int code = conn.getResponseCode();
			return "Groq reachable, HTTP code: " + code;

		} catch (Exception e) {
			return "FAILED: " + e.getClass().getSimpleName() + " - " + e.getMessage();
		}
	}

	@GetMapping("/debug/test")
	public String test() throws Exception {
		return java.net.InetAddress.getByName("generativelanguage.googleapis.com").toString();
	}

}
