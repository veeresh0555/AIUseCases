package com.walk.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.walk.exception.AiServiceException;
import com.walk.exception.ApiResponse;
import com.walk.service.RagService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/ai/rag")
public class RagController {
	
	private final RagService ragService;

    public RagController(RagService ragService) {
        this.ragService = ragService;
    }
    
    @GetMapping("/ask")
    public ResponseEntity<?> ask(@RequestParam String question) {
    	 try {
    	String response = ragService.askQuestion(question);
    	
    	return ResponseEntity.ok(
	            new ApiResponse<>(
	                    true,
	                    response,
	                    null,
	                    System.currentTimeMillis()
	            )
	    ); 
    	 } catch (Exception ex) {
		        throw new AiServiceException("AI service failed: " + ex.getMessage(), ex);
		    }
    }
	
	

}
