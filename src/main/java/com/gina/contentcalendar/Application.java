package com.gina.contentcalendar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.web.client.RestClient;

import java.util.Arrays;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
//		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
//		Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
//		RestClient restClient = (RestClient) context.getBean("restClient");
//		System.out.println(restClient);
		SpringApplication.run(Application.class, args);
	}

}
