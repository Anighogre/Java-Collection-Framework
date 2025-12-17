package com.ani.treeMap;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;

public class TreeMapDemo1
{
	public static void main(String[] args) {
		TreeMap tm = new TreeMap();
		
		tm.put("One", 1);
		tm.put("Two", null);
		tm.put("Three", 3);
		tm.put("Four", true);
		
		displayMap(tm);
		tm.forEach((k, v)-> System.out.println(k+" -> "+v));
		
		
	}
	
	public static void displayMap(TreeMap map)
	{
		Collection c = map.entrySet();
		Iterator i = c.iterator();
		
		i.forEachRemaining(x -> System.out.println(x));
	}
}
