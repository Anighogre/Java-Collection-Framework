package com.ani.vector;

import java.util.Collections;
import java.util.List;
import java.util.Vector;

record Product(Integer id, String name, Double price) implements Comparable<Product>
{

	@Override
	public int compareTo(Product p2) {
		// TODO Auto-generated method stub
		return this.id().compareTo(p2.id());
	}
	
}

public class VectorDemo4 
{
	public static void main(String[] args) {
		List<Product> listOfProduct = new Vector<Product>();
		
		listOfProduct.add(new Product(333, "mobile", 32000D));
		listOfProduct.add(new Product(111, "laptop", 67000D));
		listOfProduct.add(new Product(222, "Camera", 30000D));
		
		System.out.println("Printing original data :");
		System.out.println("-----------------------------------------");
		listOfProduct.forEach(System.out::println);
		 
		Collections.sort(listOfProduct); // jdk 1.2 [compareTo()]
		
		System.out.println("-----------------------------------------");
		System.out.println("Printing Data After sorting based on ID :");
		System.out.println("-----------------------------------------");
		listOfProduct.forEach(System.out::println);
		
		listOfProduct.sort((p1, p2)-> p1.name().compareTo(p2.name())); // jdk 1.8
		System.out.println("-----------------------------------------");
		System.out.println("Printing Data After sorting based on Name :");
		System.out.println("-----------------------------------------");
		listOfProduct.forEach(System.out::println);
		
	}
}
