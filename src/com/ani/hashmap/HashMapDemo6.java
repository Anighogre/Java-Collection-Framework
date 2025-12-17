package com.ani.hashmap;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo6 
{
	public static void main(String[] args) {
		
		// find the frequency of each word
		
		String str = "Java is fun, Java is powerful Java is greate";
		
		String[] words = str.split(" ");
		
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		
		for(String word : words)
		{
			map.put(word, map.getOrDefault(word, 0)+1);
		}
		
		System.out.println("word frequency :"+map);
		
		for(Map.Entry<String, Integer> entry : map.entrySet())
		{
			System.out.println(entry.getKey()+" : "+entry.getValue());
		}
		
	}
}
