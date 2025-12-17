package com.ani.hashmap_internal;

import java.util.HashMap;

public class HashMapInternal1 
{
	public static void main(String[] args) {
		HashMap<String, Integer> hm = new HashMap<String, Integer>();
		
		hm.put("A", 1);
		hm.put("A", 2);
		hm.put(new String("A"), 3);
		System.out.println(hm.size());
		System.out.println(hm);
		
		System.out.println(".........................................");
		
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		map.put(128, 1);
		map.put(128, 2);
		System.out.println("Size is :"+map.size());
		System.out.println(map);
		
		System.out.println("..........................................");
		
		HashMap<Object, Object> hm3 = new HashMap<Object, Object>();
		
		hm3.put("A", 1);
		hm3.put("A", 2);
		hm3.put(new String("A"), 3);
		hm3.put(65, 4);
		System.out.println("size is :"+hm3.size());
		System.out.println(hm3);
		
	}
}
