package com.example.First.Project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class FirstProjectApplication {

	public static void main(String[] args) {
		var context = SpringApplication.run(FirstProjectApplication.class, args);
		String port = context.getEnvironment().getProperty("server.port");
		System.out.println("\n----------------------------------------------------------");
		System.out.println("Application is running at: http://localhost:" + port);
		System.out.println("Test endpoint: http://localhost:" + port + "/v1/api/test");
		System.out.println("----------------------------------------------------------\n");
	}

}
