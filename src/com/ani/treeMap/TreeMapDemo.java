package com.ani.treeMap;

import java.util.TreeMap;

public class TreeMapDemo
{
	public static void main(String[] args) {
		TreeMap<Object, String> tm = new TreeMap<Object, String>();
		tm.put(4, "Ravi");
		tm.put(7, "Ani");
		tm.put(3, "Raj");
		tm.put(1, "Rahul");
		tm.put(2, "Ankita");
		tm.put(5, "Dinesh");
		tm.put(6, null);
		
		
		// it will print sorted order based on the key
		System.out.println(tm);
	}
}
