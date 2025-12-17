package com.ani.hashTable;

import java.util.Hashtable;
import java.util.Map;
import java.util.Map.Entry;

public class HashtableDemo 
{
	public static void main(String[] args) {
		Hashtable<Integer, String> map = new Hashtable<Integer, String>();
		map.put(1, "Java");
		map.put(2, "is");
		map.put(3, "best");
		map.put(4, "language");
		
//		map.put(5, null);  // NullPointerException
		
		System.out.println(".....................");
		
		for(Map.Entry<Integer, String> entry : map.entrySet())
		{
			System.out.println(entry.getKey()+" = "+entry.getValue());
		}
	}
}
