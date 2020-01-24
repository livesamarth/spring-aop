package com.samarth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig 
{
	@Bean
	public Service getService()
	{
		return new Service();
	}
	
	@Bean
	public Aspect getAspect()
	{
		return new Aspect();
	}

}
