package com.ani.hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class HashMapDemo2 
{
	public static void main(String[] args) {
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		
		map.put(101, "Scott");
		map.put(102, "Smith");
		map.put(103, "Martin");
		map.put(104, "Aryan");
		
		System.out.println("Student Records : "+ map);
		
		int searchId = 105;
		String stdName = map.get(searchId); // if id is not available then it will return null
		
		Optional<String> optional = Optional.ofNullable(stdName);
		System.out.println(optional.orElse("Id is not available"));
		
		System.out.println(map.put(103, "Rahul")); // it will return old key value
		System.out.println("Updated Record :"+map);
		
		map.remove(104);
		System.out.println("records after removal :"+map);
		
		int idToCheck = 101;
		System.out.println("Does id :"+ idToCheck+" exists? "+map.containsKey(idToCheck));
		
		String nameToCheck = "Scott";
		System.out.println("Does name :"+nameToCheck+" exists? "+map.containsValue(nameToCheck));
		
		System.out.println("Iterating through records :");
		for(Map.Entry<Integer, String> entry : map.entrySet())
		{
			System.out.println("ID :"+entry.getKey()+", Name :"+entry.getValue());
		}
		
		map.clear();
		System.out.println("All records Cleaared :"+map);
	}
}
