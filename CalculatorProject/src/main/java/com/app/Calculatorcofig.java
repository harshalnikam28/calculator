package com.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Calculatorcofig {
	
	@Bean
	public Calculator cal()
	{
		Calculator c = new Calculator();
		return c;
	}

	
}
