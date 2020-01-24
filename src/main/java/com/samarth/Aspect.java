package com.samarth;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

@org.aspectj.lang.annotation.Aspect
@Component
@EnableAspectJAutoProxy
public class Aspect 
{
	@Around("execution(* com.samarth.Service.getAllDetails())")
	public void aroundMethod1(ProceedingJoinPoint jp) throws Throwable
	{
		long startTime = System.currentTimeMillis();
		jp.proceed();
		long endTime = System.currentTimeMillis();
		System.out.println(jp + " invoked at " + startTime);
		System.out.println("Total time taken: " + (endTime - startTime) + "ms");
	}
	
	@Around("execution(* com.samarth.Service.getDetails(..))")
	public void aroundMethod2(ProceedingJoinPoint jp) throws Throwable
	{
		long startTime = System.currentTimeMillis();
		jp.proceed();
		long endTime = System.currentTimeMillis();
		System.out.println(jp + " invoked at " + startTime);
		System.out.println("Total time taken: " + (endTime - startTime) + "ms");
	}
}
