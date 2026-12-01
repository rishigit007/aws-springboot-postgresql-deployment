package com.example.SampleDbConAWS;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DummyAppApplication {

	public static void main(String[] args) {
		System.out.println("Java timezone = " + java.util.TimeZone.getDefault());
		System.out.println("Java ZoneId   = " + java.time.ZoneId.systemDefault());
		SpringApplication.run(DummyAppApplication.class, args);
	}

}
