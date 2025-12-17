package com.ani.linked_list;

import java.util.LinkedList;
import java.util.ListIterator;

/*
 * ListIterator methods (add(), set(), remove())
 */

public class LinkedListDemo3 
{
	public static void main(String[] args) {
		LinkedList<String> city = new LinkedList<String>();
		city.add("Kolkata"); // Beng Hyd ampt mum 
		city.add("Bengalore");
		city.add("Hyderabad");
		city.add("Pune");
		
		// cursor
		System.out.println(city);
		
		ListIterator<String> listItr = city.listIterator();
		while(listItr.hasNext())
		{
			String cityName = listItr.next();
			
			if(cityName.equals("Kolkata"))
			{
				listItr.remove();
			}
			else if(cityName.equals("Hyderabad"))
			{
				listItr.add("Ammerpet");
			}
			else if(cityName.equals("Pune"))
			{
				listItr.set("Mumbai");
			}
		}
		
		city.forEach(System.out::println);
		
	}
}
