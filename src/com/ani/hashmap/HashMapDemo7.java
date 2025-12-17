package com.ani.hashmap;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo7 
{
	public static void main(String[] args) {
		
		// V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction)
		
		Map<String, Integer> map = new HashMap<String, Integer>();
		
		map.computeIfAbsent("A", key -> key.length());
		map.computeIfAbsent("A", key -> 100); // key already present do nothing
		map.computeIfAbsent("B", key -> 200);
		map.computeIfAbsent("C", key -> null); // function return null do nothing
		map.computeIfAbsent(null, key -> 300);
		
		System.out.println(map);
		
	}
}
