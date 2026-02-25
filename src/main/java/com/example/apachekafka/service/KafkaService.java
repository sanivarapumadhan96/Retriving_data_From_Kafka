package com.example.apachekafka.service;


import com.example.apachekafka.model.Employee;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {
	
	private String message;
	
	@KafkaListener(topics ="Mounika", groupId = "consumer-group")
	public void consume(Employee employee) {
		 message = employee  +  "Got the data thanks Madhan Wish you same";
		System.out.println(message);
	}

	public String getMessage() {
		return message;
	}	
}
