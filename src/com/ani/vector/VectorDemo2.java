package com.ani.vector;

import java.util.Vector;

public class VectorDemo2 
{
	public static void main(String[] args) {
		Vector<Integer> listofNumber = new Vector<Integer>(100, 10);
		System.out.println("Initial Capacity :"+listofNumber.capacity());
		
		for(int i=0; i<=99; i++)
		{
			listofNumber.add(i);
		}
		
		System.out.println("Vector capacity after adding 100 elements :"+listofNumber.capacity());
		System.out.println("vector size after adding 100 elementts :"+listofNumber.size());
		
		listofNumber.add(999);
		System.out.println("vector capacity after adding 101 elements :"+listofNumber.capacity());
		System.out.println("vector size after adding 101 elements :"+listofNumber.size());

	}
}
