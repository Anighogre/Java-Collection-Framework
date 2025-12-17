package com.ani.identity_hash_map;

import java.util.HashMap;
import java.util.IdentityHashMap;

public class IdentityHashMapDemo1 
{
	public static void main(String[] args) {
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		map.put(new String("Java"), 100);
		map.put("Java", 200);
		
		System.out.println("HashMap size is :"+map.size());
		
		System.out.println("...............................");
		
		IdentityHashMap<String, Integer> imap = new IdentityHashMap<String, Integer>();
		imap.put(new String("Java"), 1000);
		imap.put("Java", 2000);
		
		System.out.println("IdentityHashMap size is :"+imap.size());
	}
}
