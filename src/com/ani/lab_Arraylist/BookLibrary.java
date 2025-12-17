package com.ani.lab_Arraylist;

import java.util.Scanner;

public class BookLibrary 
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Library l1 = new Library();
		
		while(true)
		{
			System.out.println("1. Add Book\r\n"
					+ "2. Display Books\r\n"
					+ "3. Update Quantity\r\n"
					+ "4. Delete Book\r\n"
					+ "5. Exit");
			
			System.out.print("Choose an option: ");
			int choice = Integer.parseInt(sc.nextLine());
			
			switch(choice)
			{
			case 1 ->{
				System.out.print("Enter Title: ");
				String title = sc.nextLine();
				
				System.out.print("Enter Author: ");
				String author = sc.nextLine();
				
				System.out.print("Enter ISBN: ");
				long isbn = Long.parseLong(sc.nextLine());
				
				System.out.print("Enter Price: ");
				double price = Double.parseDouble(sc.nextLine());
				
				System.out.print("Enter Quantity: ");
				int qty = Integer.parseInt(sc.nextLine());
			
				l1.addBook(new Book(title, author, isbn, price, qty));
			}
			case 2 ->{
				l1.displayAllBooks();
			}
			case 3 ->{
				System.out.println("Enter ISBN: ");
				long isbn = Long.parseLong(sc.nextLine());
				
				l1.updateBookQuantityByISBN(isbn);
			}
			case 4 ->{
				System.out.println("Enter Book Title :");
				String title = sc.nextLine();
				
				l1.deleteBookByTitle(title);
			}
			case 5 ->{
				System.out.println("Exiting from the Application. Thank you!!!");
				System.exit(0);
			}
			default ->{
				System.err.println("Invalid Option");
			}
			}
		}
	}
}
