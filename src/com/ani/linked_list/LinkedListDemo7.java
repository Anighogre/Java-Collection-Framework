package com.ani.linked_list;

import java.util.LinkedList;

public class LinkedListDemo7 
{
	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<String>();
		list.add("Item 2");
		list.add("Item 3");
		list.add("Item 4");
		list.add("Item 5");
		list.add("Item 6");
		list.add("Item 7");
		
		list.add("Item 9"); // 2, 3, 4, 5, 6, 7, 9
		
		list.add(0, "Item 0"); // 0, 2, 3, 4, 5, 6, 7, 9 
		list.add(1, "Item 1"); // 0, 1, 2, 3, 4, 5, 6, 7, 9 
		
		list.add(8, "Item 8");// 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 
		list.add(9, "Item 10");// 0, 1, 2, 3, 4, 5, 6, 7, 8, 10, 9 
		
		System.out.println(list);
		
		list.remove("Item 5"); //0, 1, 2, 3, 4, 6, 7, 8, 10, 9 
		System.out.println(list);
		
		list.removeLast(); //0, 1, 2, 3, 4, 6, 7, 8, 10
		System.out.println(list);
		
		list.removeFirst();  // 1, 2, 3, 4, 6, 7, 8, 10
		System.out.println(list);
		
		list.set(0, "Ajay"); // Ajay, 2, 3, 4, 6, 7, 8, 10
		list.set(1, "Vijay"); // Ajay, vijay, 3, 4, 6, 7, 8, 10
		list.set(2, "Anand"); // Ajay, Vijay, Anand, 4, 6, 7, 8, 10
		list.set(3, "Aman"); // Ajay, Vijay, Anand, Aman, 6, 7, 8, 10
		list.set(4, "Suresh"); // Ajay, Vijay, Anand, Aman, Suresh, 7, 8, 10
		list.set(5, "Ganesh"); // Ajay, Vijay, Anand, Aman, Suresh, Ganesh, 8, 10
		list.set(6, "Ramesh"); // Ajay, Vijay, Anand, Aman, Suresh, Ganesh, Ramesh, 10
		System.out.println(list);
		
		
		
		
	}
}
