package com.amine.twin1;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@SpringBootApplication
@EnableScheduling
@Slf4j
public class Twin1Application {

	public static void main(String[] args) {
		SpringApplication.run(Twin1Application.class, args);

	}
//	@Scheduled(fixedDelay = 60000)
//	public void fixedDelayMethod() {
//		log.info("Method with fixed delay");
//	}
}
