package com.ani.lab_10_nov;

import java.util.Scanner;
import java.util.Vector;

public class LibraryManagement
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Library l1 = new Library();
		
			
			Vector<Book> v1 = new Vector<Book>();
			v1.add(new Book(101, "java", "jems"));
			v1.add(new Book(102, "C", "Denis"));
			v1.add(new Book(103, "HTML", "tim"));
			v1.add(new Book(104, "Python", "kobra"));
		
			while(true)
			{

				System.out.println("\nSelect from the Menu :\r\n"
						+ "	 1) Display Books Available in the Library :\r\n"
						+ "	 2) Search a Book in the Library :\r\n"
						+ "	 3) Issue a Book from the Library :\r\n"
						+ "	 4) Exit from the application :\n");
				
					System.out.println("Select your Choice :");
					int choice = Integer.parseInt(sc.nextLine());
					
				switch(choice)
				{
				case 1 ->{
					l1.displayAvailableBooks(v1);
				}
				case 2 ->{
					l1.searchBook(v1, sc);
				} 
				case 3 ->{
					l1.issueBook(v1, sc);
				}
				case 4 ->{
					System.out.println("Thank you for Visiting..");
					System.exit(0);
				}
				}
			}
		
	}
}
