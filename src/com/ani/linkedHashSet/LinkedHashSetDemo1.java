package com.ani.linkedHashSet;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo1
{
	public static void main(String[] args) {
		LinkedHashSet<Integer> lhs = new LinkedHashSet<Integer>();
		
		lhs.add(10);
		lhs.add(5);
		lhs.add(15);
		lhs.add(20);
		lhs.add(5);
		
		System.out.println("LinledHashSet elements :"+lhs);
		System.out.println("LinkedHashSet size :"+lhs.size());
		
		int elementToCheck = 15;
		if(lhs.contains(elementToCheck))
		{
			System.out.println(elementToCheck+ " is present in the LinkedHashSet");
		} else {
			System.out.println(elementToCheck+ " is not present in the LinkedHashSet");
		}
		
		int elementToRemove = 10;
		lhs.remove(elementToRemove);
		
		System.out.println("After removing "+elementToRemove+" LinkedHashSet elements :"+lhs);
		
		lhs.clear();
		System.out.println("After clearing, LinlkedHashSet elements :"+lhs);
		
	}
	
}
