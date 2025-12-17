package com.ani.priority_queue;

import java.util.PriorityQueue;
import java.util.Scanner;

public class PriorityQueueDemo5 
{
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		PriorityQueue<Integer> p = new PriorityQueue<Integer>();
		int choice;
		
		do
		{
			System.out.println("\n====== Priority Queue Menu ======");
			System.out.println("1. Insert Element");
			System.out.println("2. Remove head element poll()");
			System.out.println("3. View head element peek()");
			System.out.println("4. Display PriorityQueue");
			System.out.println("5. Exit");
			System.out.print("Enter Your Choice :");
			choice = Integer.parseInt(sc.nextLine());
			
			switch(choice)
			{
			case 1 -> {
				System.out.println("Enter Element to insert :");
				int ele = Integer.parseInt(sc.nextLine());
				p.add(ele);
				System.out.println(ele +" inserted successfully");
			}
			case 2 ->{
				if(p.isEmpty())
				{
					System.err.println("PriorityQueue is empty!");
				} else {
					System.out.println("Removed :"+p.poll());
				}
			}
			case 3 ->{
				if(p.isEmpty())
				{
					System.err.println("priorityQueue is empty!");
				} else {
					System.out.println("Head element :"+p.peek());
				}
			}
			case 4 ->{
				System.out.println("PriorityQueue :"+p);
			}
			case 5 ->{
				System.out.println("Thank You!!");
				System.out.println("Exiting....");
			}
			default ->{
				System.err.println("Invalid choice!!");
			}
			}
		} while(choice != 5);
		sc.close();
	}
}
