package com.ani.hashmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class HashMapDemo1 
{
	public static void main(String[] args) {
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(1, "Vanilla");
		hm.put(2, "ButterScotch");
		hm.put(3, "Chocolate");
		hm.put(4, "Cotton candy");
		
		System.out.println("By using toString mehod :");
		System.out.println("HashMap :"+hm);
		
		System.out.println("By using forEach method :");
		hm.forEach((k, v)-> System.out.println(k +" - > "+v));
		
		String value = hm.get(2);
		System.out.println("Value for key 2 :"+value);
		
		value = hm.getOrDefault(5, "Key is not available!!");
		System.out.println("Value for key 5 :"+value);
		
		boolean haskey = hm.containsKey(3);
		System.out.println("HashMap contains key 3 :"+haskey);
		
		boolean hasValue = hm.containsValue("Vanilla");
		System.out.println("HashMap contains value 'Vanilla' :"+hasValue);
		
		hm.remove(1);
		System.out.println("hashMap after removing key 1 :"+hm);
		
		System.out.println("Iterating Through Hashmap :");
		Iterator<Entry<Integer, String>> itr = hm.entrySet().iterator();
		
		while(itr.hasNext())
		{
			Entry<Integer,String> entry = itr.next();
			System.out.println("Key is :"+entry.getKey()+"  value is :"+entry.getValue());
		}
		
		
		System.out.println("Iterating through Iterator");
		Iterator<Entry<Integer, String>> itr2 = hm.entrySet().iterator();
		itr2.forEachRemaining(entry -> System.out.println(entry));
		
		
		int size = hm.size();
		System.out.println("Size of Hashmap :"+size);
		
		hm.clear();
		System.out.println("Hashmap after clearing :"+hm); // {}
		System.out.println("Is map empty :"+hm.isEmpty());
	}
}
