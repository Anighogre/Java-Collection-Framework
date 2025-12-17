package com.ani.linked_list;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo1 
{
	public static void main(String[] args) {
		LinkedList<Object> list = new LinkedList<Object>();
		list.add("Ani");
		list.add("Vijay");
		list.add("Ravi");
		list.add("Ani");
		list.add(null);
		list.add(42);
		
		System.out.println("1st position element is :"+list.get(1));
		
		// Iterator interface
		
		Iterator<Object> iterator = list.iterator();
		iterator.forEachRemaining(System.out::println);
	}
}
