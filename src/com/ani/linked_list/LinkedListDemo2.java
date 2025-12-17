package com.ani.linked_list;

import java.util.ArrayList;
import java.util.LinkedList;

/*
 * In this program It is clear that LinkedList is best choice for frequent insertion and deletion
 */

public class LinkedListDemo2
{
	public static void main(String[] args) {
		final int ITERATION = 100000;
		
		long startTime = System.currentTimeMillis();
		
		ArrayList<Integer> al = new ArrayList<Integer>();
		
		for(int i=0; i<=ITERATION; i++)
		{
			al.add(0, i);
		}
		
		long endTime = System.currentTimeMillis();
		
		System.out.println("Time taken by ArrayList class :"+(endTime-startTime)+" ms");
		
		
		startTime = System.currentTimeMillis();
		
		LinkedList<Integer> list = new LinkedList<Integer>();
		
		for(int i=0; i<=ITERATION; i++)
		{
			list.add(0, i);
		}
		
		endTime = System.currentTimeMillis();
		
		System.out.println("Time taken by LinkedList class :"+(endTime -startTime+" " ));
	}
}
