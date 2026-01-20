package com.eam.util;

import java.util.Scanner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages="com.eam")
public class MyConfig {
	/*
	 * bean definition:methods that create objects for inbuilt
	 * classes and return same object
	 * also must be annotated with @Bean
	 */
	@Bean("scanner")
	public Scanner getScan() {
		Scanner scanner=new Scanner(System.in);
		return scanner;
	}

}
