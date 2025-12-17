package com.ani.hashmap;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo8 
{
	public static void main(String[] args) {
		
		Map<String, Integer> map = new HashMap<String, Integer>();
		
		map.merge("A", 10, (oldval, newval) -> oldval + newval);
		map.merge("A", 15, (oldval, newval) -> oldval + newval);
		map.merge("A", 25, (oldval, newval) -> oldval + newval);
		map.merge("B", 25, (oldval, newval) -> oldval + newval);
		map.merge("B", 25, (oldval, newval) -> oldval + newval);
		
		System.out.println(map);
		
		System.out.println("............................");
		
		Map<String, Integer> map2 = new HashMap<String, Integer>();
		
		map2.computeIfAbsent("A", key -> key.length());
		map2.computeIfAbsent("B", key -> 10);
		map.computeIfAbsent("A", k -> 20);
		map2.computeIfAbsent("C", k -> 30);
		
		System.out.println(map2);
		
		map2.merge("B", 25, (oldval, newval) -> oldval + newval);
		System.out.println(map2);
		
		System.out.println("=================================");
		
		map2.merge("C", 30, (o, n) -> null);
		System.out.println(map2);
		
		
	}
}
