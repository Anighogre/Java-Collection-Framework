package com.ani.hashmap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class HashMapDemo10 
{
	public static void main(String[] args) {
		
		
		Map<String, Integer> flights = new HashMap<String, Integer>();
		
		flights.put("Mumbai", 5500);
		flights.put("Bangalore", 7000);
		flights.put("Cheennai", 6500);
		flights.put("Vizag", 5000);
		flights.put("Goa", 8000);
		
		// find cheapest flight price
		
		String key = Collections.min(flights.entrySet(), (f1, f2) -> f1.getValue()
												.compareTo(f2.getValue()))	
																.getKey();
		
		System.out.println("Cheapest flight is :"+flights.get(key));
		
	}
}
