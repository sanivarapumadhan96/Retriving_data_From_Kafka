package com.example.apachekafka.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.apachekafka.service.KafkaService;

@RestController
@RequestMapping("/kafka")
public class Controller {
	
	@Autowired
	private KafkaService kafkaService;
	
	@GetMapping("/get-details")
	public ResponseEntity<String> getEmployee(){
		
		String response = kafkaService.getMessage();
		return new ResponseEntity<String>(response, HttpStatus.OK);
	}
}
