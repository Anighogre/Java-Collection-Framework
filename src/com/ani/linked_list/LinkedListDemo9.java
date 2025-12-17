package com.ani.linked_list;

import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListDemo9 
{
	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<String>();
		
		list.add("A");
		list.add("B");
		list.add("C");
		list.add("D");
		
		ListIterator<String> itr = list.listIterator();
		
		System.out.println("forward traversall :");
		while(itr.hasNext())
		{
			int nextIndex = itr.nextIndex();
			String next = itr.next();
			System.out.println("Index "+nextIndex+" -> "+next);	
		}
		System.out.println("\nBackward traversal :");
		while(itr.hasPrevious())
		{
			int previousIndex = itr.previousIndex();
			String previous = itr.previous();
			System.out.println("Index "+previousIndex+" -> "+previous);
		}
		
		// Jump directly to index 2
		System.out.println("\nStart Iterator from Index 2 :");
		ListIterator<String> it2 = list.listIterator(3);
		while(it2.hasNext())
		{
			System.out.println("Index "+it2.nextIndex()+" -> "+it2.next());
		}
	}
}
