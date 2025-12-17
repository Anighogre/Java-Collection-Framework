package com.ani.Course_Registration_Sys_using_HashMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

public class CourseRegistration 
{
	public static void main(String[] args) {
		HashMap<String, List<String>> hm = new HashMap<String, List<String>>();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter gen");
		char gen = sc.next().charAt(0);
		
		while(true)
		{
			System.out.println("\n\n--- Course Registration Menu ---\r\n"
					+ "1. Register student to course\r\n"
					+ "2. Remove student from course\r\n"
					+ "3. View course-wise student list\r\n"
					+ "4. Exit\r\n"
					+ "Enter your choice:  ");
			
			int choice = Integer.parseInt(sc.nextLine());
			
			
			switch(choice)
			{
			case 1 ->{
				System.out.println("Enter course name: ");
				String course = sc.nextLine();
				
				System.out.println("Enter student name: ");
				String name = sc.nextLine();
				
				hm.computeIfAbsent(course, key -> new ArrayList<String>()).add(name);
				System.out.println(name+" registered to "+course);
			}
			case 2 ->{
				System.out.println("Enter course name: ");
				String course = sc.nextLine();
				
				System.out.println("Enter student name: ");
				String name = sc.nextLine();
				
				
				hm.computeIfPresent(course, (key, val) -> {
				if(val.remove(name))
					{
						System.out.println(name+" : has removed from "+course);
					} else {
						System.err.println(name+" : has NOT removed from "+course);
					}
				return val;
				});
		
			}
			case 3 ->{
				System.out.println("Course → Students List:");
				
				for(Map.Entry<String, List<String>> entry : hm.entrySet())
				{
					System.out.println(entry.getKey()+" -> "+entry.getValue());
				}
			}
			case 4 ->{
				System.out.println("Exiting Course Registration System.");
				System.exit(0);
			}
			}
		}
	}
}
