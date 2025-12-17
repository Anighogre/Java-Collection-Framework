package com.ani.lab_10_nov;

import java.util.Scanner;
import java.util.Vector;

public class Library
{
	public void displayAvailableBooks(Vector<Book> book)
	{
		System.out.println("Available Books in the Library :");
		for(Book b : book)
		{
			System.out.println(b);
		}
	}
	
	
	public void issueBook(Vector<Book> book, Scanner sc)
	{
		System.out.println("Enter Book id which for Book issue :");
		int id = Integer.parseInt(sc.nextLine());
		
		boolean flag = false;
		
		for(Book b1 : book)
		{
			if(b1.id().equals(id))
			{
				System.out.println("Issued: ");
				System.out.println(b1);
				book.remove(b1);
				flag = true;
				break;
			}
		}
		
		if(!flag)
		{
			System.err.println(" Book with ID "+id+" not found.");
		}
		
	}
	
	public void searchBook(Vector<Book> book, Scanner sc)
	{
		System.out.println("Enter keyword to search by title or author: ");
		String title = sc.nextLine();

		
	for(Book b1 : book)
	{
		if(b1.title().equalsIgnoreCase(title) || b1.author().equalsIgnoreCase(title))
		{
			System.out.print("Found: ");
			System.out.println(b1);
			break;
		} else {
			System.err.println("No matching books found.");
		}
	}
		
	}
	
	
}
