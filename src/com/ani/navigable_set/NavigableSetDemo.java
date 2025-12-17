package com.ani.navigable_set;

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSetDemo 
{
	public static void main(String[] args) {
		NavigableSet<Integer> set = new TreeSet<Integer>();
		set.add(1);
		set.add(2);
		set.add(3);
		set.add(4);
		set.add(5);
		set.add(6);
		
		System.out.println("lower(3) :"+set.lower(3)); // just below than the specified element or null
		System.out.println("floor(3) :"+set.floor(3)); //  Equal, less or null
		System.out.println("higher(3) :"+set.higher(3));
		System.out.println("ceiling(3) :"+set.ceiling(3)); // Equa, greater, null
		
		
	}
}
