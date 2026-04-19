package com.example.EurekaServiceForECOM;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServiceForEcomApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServiceForEcomApplication.class, args);
	}

}
