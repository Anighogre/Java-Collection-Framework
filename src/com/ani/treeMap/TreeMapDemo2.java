package com.ani.treeMap;

import java.util.TreeMap;

public class TreeMapDemo2 
{
	public static void main(String[] args) {
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Key2", "Value2");
		map.put("Key3", "Value3");
		map.put("Key1", "Value1");
		
		System.out.println(map);
	}
}
