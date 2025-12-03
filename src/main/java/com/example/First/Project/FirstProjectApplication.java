package com.example.First.Project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication
public class FirstProjectApplication {

	public static void main(String[] args) {
		var context = SpringApplication.run(FirstProjectApplication.class, args);
		String port = context.getEnvironment().getProperty("server.port");
		System.out.println("\n----------------------------------------------------------");
		System.out.println("Application is running at: http://localhost:" + port + "/swagger-ui.html");
		System.out.println("----------------------------------------------------------\n");
	}

}
