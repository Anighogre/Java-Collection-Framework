package com.ani.lab_Arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Library 
{
	private ArrayList<Book> books;
	
	Scanner sc = new Scanner(System.in);
	

	public Library() 
	{	
		this.books = new ArrayList<Book>();
	}
	
	private boolean Validate(Book b) {
		for (Book book : books) {
			if(book.getISBN()==b.getISBN()) {
				return false;
			}
		}
		return true;
	}
	
	public void addBook(Book book)
	{
			if (Validate(book)) {
				books.add(book);
				System.out.println("Book added successfully.\n");
			} else {
				System.err.println("Book with the same ISBN ..... already exists.");
			}
	}
	
	private Book searchBookByISBN(long ISBN)
	{
		for(Book b : books)
		{
			if(ISBN == b.getISBN())
			{
				return b;
			} 
		}
		return null;
	}
	
	public void displayAllBooks()
	{
		for (Book book : books) {
			System.out.println(book.displayBook());
		}
	}
	
	public void updateBookQuantityByISBN(long ISBN)
	{
		Book searchBookByISBN = searchBookByISBN(ISBN);
		System.out.println("Updating quantity of book : ");
		System.out.println("Enter New Quantity :");
		int newQTY = Integer.parseInt(sc.nextLine());
		searchBookByISBN.setQuantity(newQTY);
		System.out.println("Quantity updated successfully.new quantity = "+searchBookByISBN.getQuantity());
	}
	
	public void deleteBookByTitle(String title)
	{
		if(title==null || title.trim().isEmpty() || title.equals("null"))
		{
			System.err.println("Book Title cannot be blank");
			System.exit(0);
		}
		for(Book b: books)
		{
			if(b.getTitle().equals(title))
			{
				System.out.println(b.getTitle());
				books.remove(b);
				System.out.println(title+" book has removed successfully...");
				break;
			}
		}
	}
}
