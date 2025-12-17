package com.ani.vector;

import java.util.Collections;
import java.util.Enumeration;
import java.util.Vector;

public class VectorDemo3 
{
	public static void main(String[] args) {
		int arr[] = {10, 56, 34, 90, 87};
		
		Vector<Integer> numbers = new Vector<Integer>();
		
		for(int i=0; i<arr.length; i++)
		{
			numbers.add(arr[i]);
		}
		
		System.out.println("Original Data :");
		Enumeration<Integer> elements = numbers.elements();
		while(elements.hasMoreElements())
		{
			System.out.println(elements.nextElement());
		}
		
		System.out.println("Min value :"+Collections.min(numbers));
		System.out.println("Max value :"+Collections.max(numbers));
		Collections.sort(numbers);
		System.out.println("sorted elements in ascending order :"+numbers);
		Collections.reverse(numbers);
		System.out.println("Reverse order :"+numbers);
		
		// converting vector to array 
		
		Object[] array = numbers.toArray();
		System.out.println("Printing Object Array :");
		for(Object obj : array)
		{
			System.out.println(obj);
		}
	}
}
