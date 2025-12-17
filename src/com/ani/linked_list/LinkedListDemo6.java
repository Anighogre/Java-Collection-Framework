package com.ani.linked_list;

import java.util.Iterator;
import java.util.LinkedList;

record Product(Integer id, String name)
{
	
}

public class LinkedListDemo6 
{
	public static void main(String[] args) {
		LinkedList<Product> listOfProduct = new LinkedList<Product>();
		
		listOfProduct.add(new Product(2, "ApplePhone"));
		listOfProduct.add(new Product(1, "MiPhone"));
		listOfProduct.add(new Product(3, "VivoPhone"));
		
		listOfProduct.sort((p1, p2)-> p1.id().compareTo(p2.id()));
		
		Iterator<Product> it = listOfProduct.iterator();
		it.forEachRemaining(System.out::println);
		
		System.out.println("fetch the obajet based on the index :");
		Product product = listOfProduct.get(1);
		System.out.println(product);
	}
}
