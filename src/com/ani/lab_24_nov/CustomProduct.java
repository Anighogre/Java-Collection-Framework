package com.ani.lab_24_nov;

import java.util.TreeSet;

/*
Create a record called Product which is accepting two components pid and pname.

Write one compact constructor to throw IllegalArgumentException if pid is zero or Negative.

Create one TreeSet class which will hold the Custom product object.

With the help of TreeSet constructor using Comparator interface, write the logic to sort the Product data on the following basis
 
1) Sort based on the pid in ascending order.
2) Sort based on the pid in descending order.
3) Sort based on the name in Alphabetical order.
4) Sort based on the name in Reverse order.
*/

record Product(Integer pid, String pname)
{
//	public Product 
//	{
//		if(this.pid()<0)
//		{
//			throw new IllegalArgumentException("product id cannot be Zero or negative");
//		}
//	}
}

public class CustomProduct 
{
	public static void main(String[] args) {
		
		// 1. Sort based on the pid in ascending order.
		TreeSet<Product> set = new TreeSet<>((p1,p2) -> p1.pid().compareTo(p2.pid()));
		set.add(new Product(333, "Mobile"));
		set.add(new Product(111, "Camera"));
		set.add(new Product(444, "Laptop"));
		set.add(new Product(222, "Bike"));
		set.forEach(System.out::println);
		
		System.out.println("............................");
		
		// 2) Sort based on the pid in descending order.
		
		TreeSet<Product> set1 = new TreeSet<Product>((p1, p2) -> p2.pid().compareTo(p1.pid()));
		set1.add(new Product(333, "Mobile"));
		set1.add(new Product(111, "Camera"));
		set1.add(new Product(444, "Laptop"));
		set1.add(new Product(222, "Bike"));
		
		set1.forEach(System.out::println);
		
		System.out.println(".................................");
		
		// 3) Sort based on the name in Alphabetical order.
		
		TreeSet<Product> set2 = new TreeSet<Product>((p1, p2) -> p1.pname().compareTo(p2.pname()));
		set2.add(new Product(333, "Mobile"));
		set2.add(new Product(111, "Camera"));
		set2.add(new Product(444, "Laptop"));
		set2.add(new Product(222, "Bike"));
		
		set2.forEach(System.out::println);
		
		System.out.println("..................................");
		
		// 4) Sort based on the name in Reverse order.
		
		TreeSet<Product> set3 = new TreeSet<Product>((p1, p2) -> p2.pname().compareTo(p1.pname()));
		set3.add(new Product(333, "Mobile"));
		set3.add(new Product(111, "Camera"));
		set3.add(new Product(444, "Laptop"));
		set3.add(new Product(222, "Bike"));
		
		set3.forEach(System.out::println);
	}
}
