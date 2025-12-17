package com.ani.treeSet;

import java.util.TreeSet;

record Product(Integer id, String name, Double price)
{
	
}

public class TreeSetDemo7 {
	public static void main(String[] args) {
		TreeSet<Product> ts = new TreeSet<>((p1, p2)-> p1.id().compareTo(p2.id()));
		
		ts.add(new Product(333, "Mobile", 5600d));
		ts.add(new Product(111, "Laptop", 8700d));
		ts.add(new Product(222, "Camera", 98888.0));
		
		System.out.println("Sorting based on the id :");
		ts.forEach(System.out::println);
		
		System.out.println("..............................");
		
		TreeSet<Product> ts2 = new TreeSet<Product>((p1, p2)-> Double.compare(p1.price(), p2.price()));
		
		ts2.add(new Product(333, "Mobile", 5600d));
		ts2.add(new Product(111, "Laptop", 8700d));
		ts2.add(new Product(222, "Camera", 98888.0));
		
		System.out.println("Sorting based on the price :");
		ts2.forEach(System.out::println);
	}
}
