package com.example.jenkinsdemo;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;



@SpringBootTest
class FirstJenkinsProjectApplicationTests {
	static Logger logger = LoggerFactory.getLogger(FirstJenkinsProjectApplicationTests.class);

	@Test
	void contextLoads() {
		logger.info("Application test started..");

	}

}
