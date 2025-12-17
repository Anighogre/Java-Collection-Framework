package com.ani.vector;

import java.util.Vector;

public class VectorDemo6
{
	public static void main(String[] args) {
		Vector<String> fruits = new Vector<String>();
		
		fruits.add("orange");
		fruits.add("Mango");
		fruits.add("Pomogranate");
		fruits.add("Apple");
		fruits.add("Papaya");
		fruits.add("pear");
		
		for(String fruit : fruits)
		{
			System.out.println(fruit);
			fruits.add("pear");  // java.util.ConcurrentModificationException
		}
	}
}
