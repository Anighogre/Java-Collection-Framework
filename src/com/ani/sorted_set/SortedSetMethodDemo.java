package com.ani.sorted_set;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetMethodDemo 
{
	public static void main(String[] args) {
		TreeSet<Integer> set = new TreeSet<Integer>();
		set.add(1205);
		set.add(1505);
		set.add(1545);
		set.add(1600);
		set.add(1830);
		set.add(2010);
		set.add(2100);
		
		SortedSet<Integer> sub = new TreeSet<>();
		
		sub = set.subSet(1545, 2100);
		System.out.println("Using subSet() :"+sub);
		System.out.println(sub.first());
		System.out.println(set.last());
		
		
		sub = set.headSet(1545);
		System.out.println("Using HeadSet() :"+sub); //[1205, 1505]
		
		sub = set.tailSet(1545);
		System.out.println("Using tailSet() :"+sub); // [1545, 1600, 1830, 2010, 2100]
	}
}
