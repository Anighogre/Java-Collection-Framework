package com.ani.treeSet;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetDemo2 
{
	public static void main(String[] args) {
		TreeSet<String> set = new TreeSet<String>();
		set.add("Mango");
		set.add("Grapes");
		set.add("Apple");
		set.add("Orange");
		
		System.out.println("In ascending order :");
		set.forEach(System.out::println);
		
		System.out.println("In descending Order :");
		Iterator<String> descendingIterator = set.descendingIterator();
		descendingIterator.forEachRemaining(System.out::println);
	}
}
