package com.example.jenkinsdemo;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FirstJenkinsProjectApplication {

	public static Logger logger = LoggerFactory.getLogger(FirstJenkinsProjectApplication.class);

	@PostConstruct
	public  void init(){
		logger.info("Appication main method executed..");
	}

	public static void main(String[] args) {
		logger.info("Appication main method executed..");
		SpringApplication.run(FirstJenkinsProjectApplication.class, args);
	}
}
