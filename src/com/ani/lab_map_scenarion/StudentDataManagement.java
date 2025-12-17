package com.ani.lab_map_scenarion;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Scanner;

public class StudentDataManagement 
{
	public static void main(String[] args) {
		HashMap<String, Integer> studentsMarks = new HashMap<String, Integer>();
		
		Scanner sc = new Scanner(System.in);
		
		while(true)
		{
			System.out.println("\n------ Student Management Menu ------\r\n"
					+ "1. Add Student\r\n"
					+ "2. Update Marks\r\n"
					+ "3. Delete Student\r\n"
					+ "4. Search Student\r\n"
					+ "5. Display All Students\r\n"
					+ "6. Show Topper\r\n"
					+ "7. Show Lowest Scorer\r\n"
					+ "8. Show Total and Average Marks\r\n"
					+ "9. Exit\n");
			
			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());
			
			switch(choice)
			{
			case 1 ->{
				System.out.print("Enter Student Name :");
				String name = sc.nextLine();
				
				System.out.print("Enter marks :");
				int marks = Integer.parseInt(sc.nextLine());
				studentsMarks.put(name, marks);
				System.out.println("Student added successfully!");
			}
			case 2 ->{
				System.out.print("Enter student name to update the marks : ");
				String name = sc.nextLine();
				
				System.out.print("Enter new marks: ");
				int marks = Integer.parseInt(sc.nextLine());
				
				if(studentsMarks.containsKey(name))
				{
					studentsMarks.put(name, marks);
					System.out.println("Marks updated.");
				} else {
					System.err.println("Student not found.");
				}
			}
			case 3 ->{
				System.out.print("Enter student name to delete: ");
				String name = sc.nextLine();
				
				if(studentsMarks.containsKey(name))
				{
					studentsMarks.remove(name);
					System.out.println("Student deleted.");
				} else {
					System.err.println("Student not found.");
				}
			}
			case 4 ->{
				System.out.print("Enter student name to search: ");
				String name = sc.nextLine();
				
				if(studentsMarks.containsKey(name))
				{
					for(Entry<String, Integer> entry : studentsMarks.entrySet())
					{
						if(name.equals(entry.getKey()))
						{
							System.out.println(entry.getKey()+" scored "+entry.getValue());
							break;
						}
						
					}
				} else {
					System.err.println("Student not found.");
				}
			} 
			case 5 ->{
				System.out.println("---- Student Records ----");
				studentsMarks.forEach((k, v)->System.out.println(k +" => "+v));
			}
			case 6 ->{
				Entry<String, Integer> max = Collections.max(studentsMarks.entrySet(), (t1, t2)->t1.getValue().compareTo(t2.getValue()));
				System.out.println("Topper :"+max.getKey()+" => "+max.getValue());
			}
			case 7 ->{
				Entry<String,Integer> min = Collections.min(studentsMarks.entrySet(),(t1, t2)->t1.getValue().compareTo(t2.getValue()));
				System.out.println("Lowest Scorer: "+min.getKey()+" => "+min.getValue());
			}
			case 8 ->{
				Collection<Integer> values = studentsMarks.values();
				int sum = 0;
				int count = 0;
				
				for(Integer i : values)
				{
					sum+=i;
					count++;
				}
				System.out.println("Total Marks: "+sum);
				System.out.println("Average Marks: "+((double)sum/count));
			}
			case 9 ->{
				System.out.println("Exiting... Thank you!");
				System.exit(0);
			}
			}
		}
		
	}
}
