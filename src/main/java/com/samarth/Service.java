package com.samarth;

import java.util.ArrayList;
import java.util.Scanner;

import org.springframework.stereotype.Component;

@Component
public class Service 
{
	Scanner sc = new Scanner(System.in);
	ArrayList<Student> list = new ArrayList<>();
	
	public void createList()
	{
		for(int i = 0; i < 1; i++)
		{
			System.out.println("Enter student id:");
			int id = sc.nextInt();
			System.out.println("Enter student name:");
			sc.nextLine();
			String sname = sc.nextLine();
			System.out.println("Enter student address:");
			String sadd = sc.nextLine();
			Student s = new Student(id, sname, sadd);
			list.add(s);
		}
	}
	
	public void getAllDetails()
	{
		for(Student s : list)
			System.out.println(s);
	}
	
	public void getDetails(int studentId)
	{
		for(Student s : list)
		{
			if(studentId == s.getStudentId())
			{
				System.out.println(s);
			}
		}
	}

}
