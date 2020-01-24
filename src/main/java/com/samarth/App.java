package com.samarth;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
    	ApplicationContext appContext = new AnnotationConfigApplicationContext(BeansConfig.class);
    	Service serve = appContext.getBean(Service.class);
    	serve.createList();
    	System.out.println("Enter 1 for All Details and 2 for specific student details:");
        int n = sc.nextInt();
        if(n == 1)
     	   serve.getAllDetails();
        else if(n == 2)
        {
     	   System.out.println("Enter Student ID for details:");
     	   int id = sc.nextInt();
     	   serve.getDetails(id);
        }
    }
}
