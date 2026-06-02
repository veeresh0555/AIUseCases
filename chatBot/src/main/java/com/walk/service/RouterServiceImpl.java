package com.walk.service;

import org.springframework.stereotype.Service;

@Service
public class RouterServiceImpl implements RouterService {

	
	@Override
	public boolean useSql(String question) {

        String q = question.toLowerCase();

        return q.contains("employee")
                || q.contains("leave")
                || q.contains("attendance")
                || q.contains("salary")
                || q.contains("project");
    }
	
	
}
