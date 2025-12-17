package com.ani.hashTable;

import java.util.Hashtable;

public class HashtableDem1
{
	public static void main(String[] args) {
		Hashtable<Integer, String> map = new Hashtable<Integer, String>();
		
		map.put(1, "Priyanka");
		map.put(2, "Ruby");
		map.put(3, "Vibha");
		map.put(4, "Kiran");
		
		map.putIfAbsent(5, "Bina");
		map.putIfAbsent(24, "Pooja");
		map.putIfAbsent(26, "Akshay");
		
		map.putIfAbsent(1, "sneha");
		System.out.println("Updated map :"+map);
	}
}
