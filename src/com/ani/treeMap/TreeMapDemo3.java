package com.ani.treeMap;

import java.util.TreeMap;

record Product(Integer id, String name)
{
	
}

public class TreeMapDemo3 
{
	public static void main(String[] args) {
		TreeMap<Product, String> map = new TreeMap<Product, String>((p1, p2)-> p1.id().compareTo(p2.id()));
		map.put(new Product(222, "Mobile"), "Hyderabad");
		map.put(new Product(111, "Laptop"), "Chennai");
		map.put(new Product(333, "camera"), "Pune");
		
		System.out.println(map);
	}
}
