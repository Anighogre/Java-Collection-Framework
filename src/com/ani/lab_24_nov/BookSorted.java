package com.ani.lab_24_nov;

import java.util.TreeSet;

/*
Create a record called Book which take two components name and author.

Implement this Book record with Comparable interface to sort the books based on the name using compareTo() method.

Create an ELC class BookSorted which will sort the book based on the name.

Create one TreeSet object which will hold Book as a custom object.

Insert 5 book records using custom object.

Display all the books sorted in alphabetial order.

 */

record Book(String name, String author) implements Comparable<Book>
{
	@Override
	public int compareTo(Book b2)
	{
		return this.name().compareTo(b2.name());
	}
}

public class BookSorted 
{
	public static void main(String[] args) {
		
		TreeSet<Book> set = new TreeSet<Book>((b1, b2) -> b1.compareTo(b2));
		set.add(new Book("Java", "james gosling"));
		set.add(new Book("Adv java", "gosling"));
		set.add(new Book("C", "Denis"));
		set.add(new Book("HTML", "xyz"));
		set.add(new Book("Spring", "james"));
		
		set.forEach(System.out::println);
		
		
	
		
		
	}
}
