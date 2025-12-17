package com.ani.lab_Arraylist;

public class Book 
{
	private String title, author;
	private long ISBN;
	private double price;
	private int quantity;
	
	
	public Book(String title, String author, long iSBN, double price, int quantity) {
		
		if(title == null || title.trim().isEmpty() || title.equals("null"))
		{
			System.err.println("Book Title cannot be blank or null");
			System.exit(0);
		}
		
		if(author == null || author.trim().isEmpty() || author.equals("null"))
		{
			System.err.println("Book Author cannot be blank or null");
			System.exit(0);
		}
		
		if(quantity <0)
		{
			System.err.println("Invalid quantity.");
			System.exit(0);
		}
		
		if(price <=0)
		{
			System.err.println("price can not be negative");
			System.exit(0);
		}
		this.title = title;
		this.author = author;
		ISBN = iSBN;
		this.price = price;
		this.quantity = quantity;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getAuthor() {
		return author;
	}


	public void setAuthor(String author) {
		this.author = author;
	}


	public long getISBN() {
		return ISBN;
	}


	public void setISBN(long iSBN) {
		ISBN = iSBN;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	public int getQuantity() {
		return quantity;
	}


	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public String displayBook()
	{
		return "(title="+this.title+", author="+this.author+", isbn="+this.ISBN+", price="+this.price+", quantity="+this.quantity+")";
	}
	
	
	
}
