package com.walk.exception;

import java.net.ConnectException;
import java.net.UnknownHostException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;

@RestControllerAdvice
public class RestGlobalControllerAdvice {

	  @ExceptionHandler(AiServiceException.class)
	    public ResponseEntity<ErrorResponse> handleAiException(AiServiceException ex) {

	        return buildError(
	                ex.getMessage(),
	                HttpStatus.BAD_GATEWAY
	        );
	    }

	    @ExceptionHandler(ResourceAccessException.class)
	    public ResponseEntity<ErrorResponse> handleResourceAccess(ResourceAccessException ex) {

	        Throwable root = ex.getRootCause();

	        // DNS issue
	        if (root instanceof UnknownHostException) {
	            return buildError(
	                    "Cannot resolve AI service host (DNS issue)",
	                    HttpStatus.SERVICE_UNAVAILABLE
	            );
	        }

	        // Network timeout / connection issue
	        if (root instanceof ConnectException) {
	            return buildError(
	                    "Unable to connect to AI service",
	                    HttpStatus.SERVICE_UNAVAILABLE
	            );
	        }

	        return buildError(
	                "AI service is unreachable",
	                HttpStatus.SERVICE_UNAVAILABLE
	        );
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {

	        return buildError(
	                "Unexpected server error",
	                HttpStatus.INTERNAL_SERVER_ERROR
	        );
	    }

	    private ResponseEntity<ErrorResponse> buildError(String message, HttpStatus status) {

	        ErrorResponse error = new ErrorResponse(
	                message,
	                status.value(),
	                System.currentTimeMillis()
	        );

	        return ResponseEntity.status(status).body(error);
	    }
}