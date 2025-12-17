package com.ani.hashmap;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo5 {
	public static void main(String[] args) {
		
		HashMap<String, Boolean> map = new HashMap<String, Boolean>();
		map.put("Core Java", true);
		map.put("Advance Java", true);
		map.put("HTML", false);
		map.put("JavaScript", true);
		
		System.out.println("Initial Library status :");
		map.forEach((k, v) -> System.out.println(k + " : " + v));
		
		// borrow a book
		String barrowBook = "Advance Java";
		if(map.containsKey(barrowBook) && map.get(barrowBook))
		{
			map.put(barrowBook, false);
			System.out.println(barrowBook+" Book has borrwoed Successfully");
		} else System.out.println(barrowBook+" Book is not available");			
		
		String bookReturn = "HTML";
		if(map.containsKey(bookReturn) && !map.get(bookReturn))
		{
			map.put(bookReturn, true);
			System.out.println(bookReturn + " Book has returned successfully!!");
		} else  System.out.println(bookReturn + " Book is not available");			
		
		map.forEach((k, v) -> System.out.println(k +" : " + v));
		
		// check the availability of book
		String bookToCheck = "JavaScript";
		if(map.containsKey(bookToCheck))
		{
			String availability = map.get(bookToCheck) ? "available" : "borrowed";
			System.out.println(bookToCheck + " Boom is " + availability + ".");
		} else 	System.out.println(bookToCheck +" not in the library.");
		
		// Display the final library status 
		System.out.println("Final Library status");
		for(Map.Entry<String, Boolean> entry : map.entrySet())
		{
			String status = entry.getValue() ? "Available" : "Borrowed";
			System.out.println("Book: "+entry.getKey()+", Status: "+status);
		}
	}
}
