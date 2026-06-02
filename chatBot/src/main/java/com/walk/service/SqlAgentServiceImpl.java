package com.walk.service;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class SqlAgentServiceImpl implements SqlAgentService {

	@Autowired
	 private ChatClient chatClient;
	
	
	public SqlAgentServiceImpl(ChatClient.Builder chatClientBuilder) {
		this.chatClient = chatClientBuilder.build();
	}

	    private JdbcTemplate jdbcTemplate;

	    private static final String SCHEMA = """
	        Tables:

	        employee(
	            id,
	            employee_name,
	            department,
	            joining_date
	        )

	        leave_request(
	            id,
	            employee_id,
	            start_date,
	            end_date,
	            status
	        )
	        """;

	    @Override
	    public String executeQuestion(String question) {

	        String prompt = """
	            You are a PostgreSQL expert.

	            Generate ONLY SELECT SQL.

	            Schema:

	            %s

	            Question:
	            %s

	            Return only SQL.
	            """.formatted(SCHEMA, question);

	        String sql = chatClient.prompt()
	                .user(prompt)
	                .call()
	                .content();

	        validate(sql);

	        List<Map<String,Object>> result =
	                jdbcTemplate.queryForList(sql);

	        return result.toString();
	    }

	    private void validate(String sql) {

	        String lower = sql.toLowerCase();

	        if(!lower.startsWith("select")) {
	            throw new RuntimeException(
	                    "Only SELECT allowed");
	        }

	        if(lower.contains("delete")
	                || lower.contains("update")
	                || lower.contains("drop")
	                || lower.contains("truncate")
	                || lower.contains("insert")) {

	            throw new RuntimeException(
	                    "Dangerous SQL blocked");
	        }
	    }

}
