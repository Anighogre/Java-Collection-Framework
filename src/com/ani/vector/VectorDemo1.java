package com.ani.vector;

import java.util.Collections;
import java.util.Vector;

public class VectorDemo1 
{
	public static void main(String[] args) {
		Vector<String> fruits = new Vector<String>();
		
		fruits.add("orange");
		fruits.add("Mango");
		fruits.add("Pomogranate");
		fruits.add("Apple");
		fruits.add("Papaya");
		fruits.add("pear");
		
		System.out.println("Printing the data :");
		fruits.forEach(System.out::println);
		
		System.out.println("Removing based on the index :");
		fruits.remove(2);
		fruits.forEach(System.out::println);
		
		System.out.println("Removing based on the object :");
		fruits.remove("orange");
		fruits.forEach(System.out::println);
		
		System.out.println("Sorting the object using utility classes :");
		Collections.sort(fruits);
		fruits.forEach(System.out::println);
	}
}
