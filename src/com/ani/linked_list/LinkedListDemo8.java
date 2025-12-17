package com.ani.linked_list;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class LinkedListDemo8 
{
	public static void main(String[] args) {
		List<String> list = new LinkedList<String>();
		
		list.add("A");
		list.add("B");
		list.add("C");
		
		ListIterator<String> itr = list.listIterator();
		System.out.println("Internally -> previousIndex() :"+itr.previousIndex());
		
		while(itr.hasNext())
		{
			String ele = itr.next();
			System.out.println("current Element :"+ele);
			System.out.println("Next Index :"+itr.nextIndex());
			System.out.println("Prevoius Index :"+itr.previousIndex());
			System.out.println("------------------------------------");
		}
		
		System.out.println("After traversing -> nextIndex():"+itr.nextIndex());
		System.out.println("After traversing -> previousIndex():"+itr.previousIndex());
		
	}
}
