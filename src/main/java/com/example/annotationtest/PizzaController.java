package com.example.annotationtest;

import org.springframework.boot.SpringApplication;
import org.springframework.stereotype.Component;


@Component
public class PizzaController {

	public static void main(String[] args) {
		SpringApplication.run(PizzaController.class, args); 
	}

}
