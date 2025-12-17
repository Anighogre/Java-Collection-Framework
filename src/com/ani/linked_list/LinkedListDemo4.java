package com.ani.linked_list;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

/*
 * Insertion, deletion, displaying and exit
 */

public class LinkedListDemo4 
{
	public static void main(String[] args) {
		List<Integer> list = new LinkedList<Integer>();
		
		Scanner sc = new Scanner(System.in);
		
		while(true)
		{
			System.out.println("Linked List :"+list); // []
			System.out.println("1. Insert Element");
			System.out.println("2. Delete Element");
			System.out.println("3. Display Element");
			System.out.println("4. Exit...");
			System.out.println("Enter your choice :");
			
			int choice = Integer.parseInt(sc.nextLine());
			
			switch(choice)
			{
			case 1 ->{
				System.out.println("Enter the element to insert :");
				int elementToAdd = Integer.parseInt(sc.nextLine());
				list.add(elementToAdd);
			}
			case 2 ->{
				if(list.isEmpty())
				{
					System.out.println("List is empty. Nothing to delete");
				} else {
					System.out.println("Enter the element to delete :");
					int elementToDelete = Integer.parseInt(sc.nextLine());
					boolean remove = list.remove(Integer.valueOf(elementToDelete));
					if(remove)
					{
						System.out.println(elementToDelete+" is deleted");
					} else {
						System.out.println(elementToDelete+" is not available in the list ");
					}
				}
			}
			case 3 ->{
				System.out.println("elements in the linked list :");
				list.forEach(System.out::println);
			}
			case 4 ->{
				System.out.println("Exiting the program.");
				sc.close();
				System.exit(0);
			}
			default ->{
				System.err.println("Invalid choice. please try again");
			}
			}
		}
	}
}
