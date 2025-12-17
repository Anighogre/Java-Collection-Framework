package com.ani.linked_list;

import java.util.LinkedList;

public class LinkedListDemo5 
{
	public static void main(String[] args) 
	{
		LinkedList<String> train = new LinkedList<String>();
		
		train.add("Coach A");
		train.add("Coach B");
		train.add("Coach C");
		System.out.println("Initial Train :"+train);
		
		train.addFirst("Engine");
		System.out.println("After adding engine at first :"+train);
		
		train.addLast("guard Coach");
		System.out.println("After adding Guard Coach at end :"+train);
		
		train.add(2, "Pantry Coach");
		System.out.println("After Adding Pantry Coach in middle :"+train);
		
		System.out.println("Train Reached To Destination");
		System.out.println("===============================");
		
		train.removeFirst();
		System.out.println("After removing first coach :"+train);
		
		train.removeLast();
		System.out.println("After removing last coach :"+train);
		
		train.remove(1);
		System.out.println("After removing paantry coach from middle :"+train);
		
	}
}
