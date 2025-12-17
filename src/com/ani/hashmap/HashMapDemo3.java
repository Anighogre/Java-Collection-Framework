package com.ani.hashmap;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

public class HashMapDemo3 
{
	public static void main(String[] args) {
		HashMap<Integer, String> h1 = new HashMap<Integer, String>();
		
		HashMap<Integer, String> h2 = new HashMap<Integer, String>();
		
		h1.put(1, "OCPJP");
		h1.put(2, "is");
		h1.put(3, "best");
		
		System.out.println(h1);
		
		h2.put(4, "Exam");
		
		h2.putAll(h1);
		
		System.out.println("Iterating through foreach :");
		h2.forEach((k, v)-> System.out.println(k+" : "+v));
		
		System.out.println("all the unique keys :");
		Set<Integer> keySet = h2.keySet();
		System.out.println(keySet);
		
		System.out.println("All the values :");
		Collection<String> values = h2.values();
		System.out.println(values);
		
		System.out.println(".....................................");
		
		System.out.println("Loose coupling for merging one map to another :");
		HashMap<Integer, String> hm1 = new HashMap<Integer, String>();
		
		hm1.put(1, "Ravi");
		hm1.put(2, "Rahul");
		hm1.put(3, "Rajan");	
		
		HashMap<Integer, String> hm2 = new HashMap<Integer, String>(hm1);
		System.out.println("Mapping of HashMap hm1 are :"+hm1);
		System.out.println("Mapping of HashMap hm2 are :"+hm2);
		
	}
}
