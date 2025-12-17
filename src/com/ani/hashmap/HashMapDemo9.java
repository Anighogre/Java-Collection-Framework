package com.ani.hashmap;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HashMapDemo9 
{
	public static void main(String[] args) {
		
		Map<String, List<String>> map = new HashMap<String, List<String>>();
		
		map.computeIfAbsent("Scott", key -> new ArrayList<String>()).add("Phy");
		map.computeIfAbsent("Scott", key -> new ArrayList<String>()).add("Che");
		
		map.computeIfAbsent("Alen", key -> new ArrayList<String>()).add("History");
		map.computeIfAbsent("Alen", key -> new ArrayList<String>()).add("Geography");
		
		System.out.println(map);
		
		map.computeIfPresent("Scott", (key , val) -> {
			val.add("Math"); 
			return val;
		});
		
		map.computeIfPresent("Alen", (key , val) -> {
			val.add("Economics");
			return val;
		});
		
		System.out.println("Iterating through loop :");
		
		for(Map.Entry<String, List<String>> entry : map.entrySet())
		{
			System.out.println(entry.getKey()+" : "+entry.getValue());
		}
		
		System.out.println("............................");
		
		System.out.println("Fetch only key :");
		
		Set<String> keySet = map.keySet();
		System.out.println(keySet);
		
		System.out.println("..............................");
		
		System.out.println("Fetch only values :");
		Collection<List<String>> values = map.values();
		System.out.println(values);
		
		System.out.println("===========================");
		
		System.out.println("Combine both values using stream");
		
		List<String> list2 = values.stream().flatMap(list -> list.stream())
					.toList();
		
		System.out.println(list2);
	}
}
